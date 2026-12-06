document.addEventListener("DOMContentLoaded", function() {
	
    const form = document.getElementById("content-form");

    form.addEventListener("submit", function(e) {

        let isValid = true;

        const fullname = document.getElementById("fullname").value.trim();
        const email = document.getElementById("email").value.trim();
        const mobile = document.getElementById("mobile").value.trim();
        const city = document.getElementById("city").value.trim();
        const bio = document.getElementById("bio").value.trim();
        const password = document.getElementById("password").value;
        const confirmPassword = document.getElementById("confirmPassword").value;
        const terms = document.getElementById("terms");

        const emailPattern = /^[a-z A-Z 0-9 ._%+-]+@[a-z A-Z 0-9 .-]+\.[a-z A-Z]{2,}$/;
        const passwordPattern = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,}$/;

        document.getElementById("nameError").textContent = "";
        document.getElementById("emailError").textContent = "";
        document.getElementById("mobileError").textContent = "";
        document.getElementById("cityError").textContent = "";
        document.getElementById("bioError").textContent = "";
        document.getElementById("passwordError").textContent = "";
        document.getElementById("cpasswordError").textContent = "";
        document.getElementById("termError").textContent = "";


        if (fullname.length < 3) {
            document.getElementById("nameError").textContent = "Full Name must contain at least 3 characters.";
            isValid = false;
        }

        if (!emailPattern.test(email)) {
            document.getElementById("emailError").textContent = "Please enter a valid email";
            isValid = false
        }

        if (mobile.length < 10) {
            document.getElementById("mobileError").textContent = "Enter a valid 10-digit Mobile Number.";
            isValid = false;
        }

        if (city.length < 2) {
            document.getElementById("cityError").textContent = "Please enter your City.";
            isValid = false;
        }

        if (bio.length > 300) {
            document.getElementById("bioError").textContent = "Bio should not exceed 300 characters.";
            isValid = false;
        }

        if (!passwordPattern.test(password)) {
            document.getElementById("passwordError").textContent = "Password must contain at least 8 characters, one uppercase letter, one lowercase letter and one number.";
            isValid = false;
        }

        if (password !== confirmPassword) {
            document.getElementById("cpasswordError").textContent = "Passwords do not match.";
            isValid = false;
        }

        if (!terms.checked) {
            document.getElementById("termError").textContent = "Please accept the Terms & Conditions.";
            isValid = false;
        }

        if (isValid) {
            alert("Registration successful!..");
        } else {
            alert("Please fix your errors!");
            e.preventDefault();
        }

    });
});

