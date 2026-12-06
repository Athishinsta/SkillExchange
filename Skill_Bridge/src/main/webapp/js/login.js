console.log("JS WORKING..")
const form = document.getElementById("loginForm");


form.addEventListener("submit", function(e) {

    isValid = true;

    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value.trim();
	
	const emailPattern = /^[a-z A-Z 0-9 ._%+-]+@[a-z A-Z 0-9 .-]+\.[a-z A-Z]{2,}$/;	

    const emailError = document.getElementById("emailError").textContent = "";
    const passwordError = document.getElementById("passwordError").textContent = "";


    if (!emailPattern.test(email)) {
        document.getElementById("emailError").textContent = "Please enter a valid email";
        isValid = false
    }

    if (password.length < 8) {
        document.getElementById("passwordError").textContent = "Password must contain at least 8 characters.";
        isValid = false;
    }

    if (isValid) {
        alert("Login Successful!..")
    } else {
        alert("Invalid Email or Password!..");
        e.preventDefault();
    }

});
