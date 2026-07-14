// =======================================
// Warehouse Inventory Tracker
// Login Script
// =======================================

const loginForm = document.getElementById("loginForm");

const emailInput = document.getElementById("email");
const passwordInput = document.getElementById("password");

const emailError = document.getElementById("emailError");
const passwordError = document.getElementById("passwordError");

const messageBox = document.getElementById("messageBox");

const loginBtn = document.getElementById("loginBtn");

const togglePassword = document.getElementById("togglePassword");

// ==========================
// Show / Hide Password
// ==========================

togglePassword.addEventListener("click", () => {

    if(passwordInput.type==="password"){

        passwordInput.type="text";

        togglePassword.classList.remove("fa-eye");

        togglePassword.classList.add("fa-eye-slash");

    }else{

        passwordInput.type="password";

        togglePassword.classList.remove("fa-eye-slash");

        togglePassword.classList.add("fa-eye");

    }

});

// ==========================
// Regex
// ==========================

const emailRegex=/^[^\s@]+@[^\s@]+\.[^\s@]+$/;

// ==========================
// Helper Functions
// ==========================

function showError(input,label,message){

    input.classList.add("error-input");

    input.classList.remove("success-input");

    label.textContent=message;

}

function showSuccess(input,label){

    input.classList.remove("error-input");

    input.classList.add("success-input");

    label.textContent="";

}

function showMessage(message,type){

    messageBox.innerHTML=message;

    if(type==="success"){

        messageBox.className="message-success";

    }

    else{

        messageBox.className="message-error";

    }

}

function clearMessage(){

    messageBox.innerHTML="";

    messageBox.className="";

}

// ==========================
// Live Validation
// ==========================

emailInput.addEventListener("keyup",()=>{

    if(!emailRegex.test(emailInput.value.trim())){

        showError(

            emailInput,

            emailError,

            "Enter a valid email."

        );

    }

    else{

        showSuccess(

            emailInput,

            emailError

        );

    }

});

passwordInput.addEventListener("keyup",()=>{

    if(passwordInput.value.length<8){

        showError(

            passwordInput,

            passwordError,

            "Password must be at least 8 characters."

        );

    }

    else{

        showSuccess(

            passwordInput,

            passwordError

        );

    }

});

// =======================================
// Warehouse Inventory Tracker
// Login Script
// =======================================

const loginForm = document.getElementById("loginForm");

const emailInput = document.getElementById("email");
const passwordInput = document.getElementById("password");

const emailError = document.getElementById("emailError");
const passwordError = document.getElementById("passwordError");

const messageBox = document.getElementById("messageBox");

const loginBtn = document.getElementById("loginBtn");

const togglePassword = document.getElementById("togglePassword");

// ==========================
// Show / Hide Password
// ==========================

togglePassword.addEventListener("click", () => {

    if(passwordInput.type==="password"){

        passwordInput.type="text";

        togglePassword.classList.remove("fa-eye");

        togglePassword.classList.add("fa-eye-slash");

    }else{

        passwordInput.type="password";

        togglePassword.classList.remove("fa-eye-slash");

        togglePassword.classList.add("fa-eye");

    }

});

// ==========================
// Regex
// ==========================

const emailRegex=/^[^\s@]+@[^\s@]+\.[^\s@]+$/;

// ==========================
// Helper Functions
// ==========================

function showError(input,label,message){

    input.classList.add("error-input");

    input.classList.remove("success-input");

    label.textContent=message;

}

function showSuccess(input,label){

    input.classList.remove("error-input");

    input.classList.add("success-input");

    label.textContent="";

}

function showMessage(message,type){

    messageBox.innerHTML=message;

    if(type==="success"){

        messageBox.className="message-success";

    }

    else{

        messageBox.className="message-error";

    }

}

function clearMessage(){

    messageBox.innerHTML="";

    messageBox.className="";

}

// ==========================
// Live Validation
// ==========================

emailInput.addEventListener("keyup",()=>{

    if(!emailRegex.test(emailInput.value.trim())){

        showError(

            emailInput,

            emailError,

            "Enter a valid email."

        );

    }

    else{

        showSuccess(

            emailInput,

            emailError

        );

    }

});

passwordInput.addEventListener("keyup",()=>{

    if(passwordInput.value.length<8){

        showError(

            passwordInput,

            passwordError,

            "Password must be at least 8 characters."

        );

    }

    else{

        showSuccess(

            passwordInput,

            passwordError

        );

    }

});