document.addEventListener('DOMContentLoaded', function() {
    // Configuration
    const MAX_METRICS = 4;
    const METRIC_COLORS = [
        'rgb(75, 192, 192)',
        'rgb(54, 162, 235)',
        'rgb(255, 99, 132)',
        'rgb(255, 159, 64)',
        'rgb(153, 102, 255)',
        'rgb(201, 203, 207)'
    ];

    // Elements
    const form = document.getElementById('queryForm');
    const chartCanvas = document.getElementById('resultChart');
    const metricCheckboxes = document.querySelectorAll('.metric-check');
    const submitBtn = document.getElementById('submitBtn');
    const buttonText = document.getElementById('buttonText');
    const buttonSpinner = document.getElementById('buttonSpinner');

    // State
    let chartInstance = null;
    const urlParams = new URLSearchParams(window.location.search);
    const testId = urlParams.get("testId");

    if (!testId) {
        alert("No testId provided in URL!");
    }
    // Metric selection limit
    metricCheckboxes.forEach(checkbox => {
        checkbox.addEventListener('change', function() {
            const checkedCount = document.querySelectorAll('.metric-check:checked').length;
            if (checkedCount > MAX_METRICS) {
                this.checked = false;
                showWarning(`Maximum ${MAX_METRICS} metrics can be selected`);
            }
        });
    });

    form.addEventListener('submit', async (e) => {
        e.preventDefault();

        const metrics = Array.from(document.querySelectorAll('.metric-check:checked')).map(cb => cb.value);
        if (metrics.length === 0) {
            alert("Please select at least one metric");
            return;
        }

        const mode = document.getElementById('mode').value;
        const interval = document.getElementById('interval').value;

        try {
            setLoading(true);

            const response = await fetch(`/api/tests/${testId}/visuals?metrics=${metrics.join(',')}&mode=${mode}&interval=${interval}`);

            if (!response.ok) {
                throw new Error(`Server returned ${response.status}: ${response.statusText}`);
            }

            const data = await response.json();

            if (data.length === 0) {
                showWarning("No data available for the selected parameters");
                return;
            }

            renderChart(data, metrics, mode);

        } catch (error) {
            console.error('Error:', error);
            showError(error.message || "Failed to load test results");
        } finally {
            setLoading(false);
        }
    });

    function renderChart(data, metrics, mode) {
        // Prepare datasets
        const datasets = metrics.map((metric, index) => {
            return {
                label: getMetricLabel(metric),
                data: data.map(d => ({
                    x: new Date(d.timestamp),
                    y: d.values[metric]
                })),
                yAxisID: mode === 'raw' ? `y-axis-${metric}` : 'y-axis-normalized',
                borderColor: METRIC_COLORS[index % METRIC_COLORS.length],
                backgroundColor: METRIC_COLORS[index % METRIC_COLORS.length],
                borderWidth: 2,
                pointRadius: 0,
                fill: false,
                tension: 0.1
            };
        });

        // Destroy previous chart if exists
        if (chartInstance) {
            chartInstance.destroy();
        }

        // Create new chart
        chartInstance = new Chart(chartCanvas, {
            type: 'line',
            data: { datasets },
            options: getChartOptions(mode, metrics)
        });
    }

    function getChartOptions(mode, metrics) {
        const isNormalized = mode === 'normalized';

        return {
            responsive: true,
            maintainAspectRatio: false,
            interaction: {
                mode: 'nearest',
                intersect: false,
                axis: 'x'
            },
            plugins: {
                tooltip: {
                    callbacks: {
                        label: function(context) {
                            let label = context.dataset.label || '';
                            if (label) {
                                label += ': ';
                            }
                            if (isNormalized) {
                                label += context.parsed.y.toFixed(3);
                            } else {
                                label += context.parsed.y.toFixed(2);
                            }
                            return label;
                        }
                    }
                },
                legend: {
                    position: 'top',
                    labels: {
                        boxWidth: 12,
                        padding: 20,
                        usePointStyle: true
                    }
                },
                title: {
                    display: true,
                    text: `Test Results Visualization (${mode === 'raw' ? 'Raw Values' : 'Normalized'})`,
                    font: { size: 16 }
                }
            },
            scales: {
                x: {
                    type: 'time',
                    time: {
                        tooltipFormat: 'dd MMM yyyy HH:mm:ss',
                        displayFormats: {
                            millisecond: 'HH:mm:ss.SSS',
                            second: 'HH:mm:ss',
                            minute: 'HH:mm',
                            hour: 'HH:mm',
                            day: 'MMM dd',
                            week: 'MMM dd',
                            month: 'MMM yyyy',
                            quarter: 'MMM yyyy',
                            year: 'yyyy'
                        }
                    },
                    title: {
                        display: true,
                        text: 'Time'
                    }
                },
                ...buildYAxes(metrics, isNormalized)
            }
        };
    }

    function buildYAxes(metrics, isNormalized) {
        if (isNormalized) {
            return {
                'y-axis-normalized': {
                    type: 'linear',
                    position: 'left',
                    min: 0,
                    max: 1,
                    title: {
                        display: true,
                        text: 'Normalized Value'
                    },
                    ticks: {
                        callback: function(value) {
                            return value.toFixed(2);
                        }
                    }
                }
            };
        }

        const axes = {};
        metrics.forEach((metric, index) => {
            axes[`y-axis-${metric}`] = {
                type: 'linear',
                position: index % 2 === 0 ? 'left' : 'right',
                title: {
                    display: true,
                    text: getMetricUnit(metric)
                },
                grid: {
                    drawOnChartArea: index === 0
                }
            };
        });
        return axes;
    }

    function getMetricLabel(metric) {
        const labels = {
            batteryVoltage: 'Battery Voltage',
            batteryCurrent: 'Battery Current',
            batteryTemperatureCelsius: 'Battery Temperature',
            enginePowerWatt: 'Engine Power',
            wheelPowerWatt: 'Wheel Power',
            torqueCrankNm: 'Crank Torque',
            batteryCapacity: 'Battery Capacity',
            bikeWheelSpeedKmh: 'Wheel Speed ',
            cadanceRpm: 'Cadence',
            engineRpm: 'Engine',
            rolHz: 'Rol',
            horizontalInclination: 'Horizontal Inclination',
            verticalInclination: 'Vertical inclination'
        };
        return labels[metric] || metric;
    }

    function getMetricUnit(metric) {
        const units = {
            batteryVoltage: 'Volts (V)',
            batteryCurrent: 'Amps (A)',
            batteryTemperatureCelsius: '°C',
            enginePowerWatt: 'Watts (W)',
            wheelPowerWatt: 'Watts (W)',
            torqueCrankNm: 'Newton-meters (Nm)',
            batteryCapacity: 'Percentage (%)',
            bikeWheelSpeedKmh: 'Kilometer/h (Kmh)',
            cadanceRpm: 'Revolutions Per Minute (Rpm)',
            engineRpm: 'Revolutions Per Minute (Rpm)',
            rolHz: 'Hertz (Hz)',
            horizontalInclination: 'Angle Degree (°)',
            verticalInclination: 'Angle Degree (°)'
        };
        return units[metric] || '';
    }

    function setLoading(isLoading) {
        submitBtn.disabled = isLoading;
        buttonText.textContent = isLoading ? 'Loading...' : 'Load Test Results';
        buttonSpinner.classList.toggle('d-none', !isLoading);
    }

    function showError(message) {
        alert(`Error: ${message}`);
    }

    function showWarning(message) {
        alert(`Warning: ${message}`);
    }

});