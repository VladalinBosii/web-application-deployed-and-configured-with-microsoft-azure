document.getElementById("registrationForm").addEventListener("submit", function(event) {
    // Get the password and confirm password fields
    const password = document.getElementById("password").value;
    const passwordConfirm = document.getElementById("passwordConfirm").value;

    // Get the error message span
    const passwordError = document.getElementById("passwordError");

    // Check if the passwords match
    if (password !== passwordConfirm) {
        // Prevent the form from submitting
        event.preventDefault();

        // Show the error message
        passwordError.style.display = "inline";
    } else {
        // Hide the error message
        passwordError.style.display = "none";
    }
});
