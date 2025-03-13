document.addEventListener('DOMContentLoaded', function ()  {
    const deleteButtons = document.querySelectorAll('.btn-danger');
    deleteButtons.forEach(deleteButton => {
        deleteButton.addEventListener('click', deleteTechnician)
    })
})

async function deleteTechnician(event) {
    const button = event.target.closest('button');
    const tableRow = button.closest('tr');
    const technicianId = parseInt(tableRow.id.replace('technician-', ''));
    if (isNaN(technicianId)) {
        console.error('Invalid Technician Id : ' + technicianId );
        return;
    }
    try {
        const response = await fetch(`/api/admin/delete-technician/${technicianId}`,
            {
                method: 'DELETE'
            });
        if (response.status === 204) {
            tableRow.remove();
        } else  {
            console.error('Unable to delete Technician');
            alert('Unable to delete Technician');
        }

    } catch (error) {
        console.error(error);
        alert('An error occurred while deleting the technician');
    }
}