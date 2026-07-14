// ==============================
// Show / Hide Manager Code
// ==============================

const role = document.getElementById("role");
const managerBox = document.getElementById("managerBox");

role.addEventListener("change", () => {

    if(role.value === "WAREHOUSE_MANAGER"){

        managerBox.style.display = "block";

    }else{

        managerBox.style.display = "none";

    }

});

// ==============================
// Register
// ==============================

const form = document.getElementById("registerForm");

form.addEventListener("submit", async function(e){

    e.preventDefault();

    const name=document.getElementById("name").value.trim();

    const email=document.getElementById("email").value.trim();

    const phone=document.getElementById("phone").value.trim();

    const password=document.getElementById("password").value;

    const confirmPassword=document.getElementById("confirmPassword").value;

    const selectedRole=role.value;

    const managerCode=document.getElementById("managerCode").value;

    // Validation

    if(password!==confirmPassword){

        alert("Passwords do not match.");

        return;

    }

    // Manager Security

    if(selectedRole==="MANAGER"){

        if(managerCode!=="WHM2026@Admin"){

            alert("Invalid Manager Access Code");

            return;

        }

    }

    const user = {
    name: name,
    email: email,
    phone: phone,
    password: password,
    role: selectedRole,
    managerCode: managerCode
};
    try{

        const response=await fetch("http://localhost:8082/api/users/register",{

            method:"POST",

            headers:{

                "Content-Type":"application/json"

            },

            body:JSON.stringify(user)

        });

        const message=await response.text();

        if(response.ok){

            alert("Registration Successful");

            window.location.href="login.html";

        }else{

            alert(message);

        }

    }catch(error){

        console.error(error);

        alert("Server not responding.");

    }

});
// =======================================
// Password Validation
// =======================================

passwordInput.addEventListener("keyup",()=>{

    if(!passwordRegex.test(passwordInput.value)){

        showError(

            passwordInput,

            "Min 8 chars, uppercase, lowercase, number & special character.",

            passwordError

        );

    }

    else{

        showSuccess(passwordInput,passwordError);

    }

});

// =======================================
// Confirm Password
// =======================================

confirmPasswordInput.addEventListener("keyup",()=>{

    if(passwordInput.value!==confirmPasswordInput.value){

        showError(

            confirmPasswordInput,

            "Passwords do not match.",

            confirmPasswordError

        );

    }

    else{

        showSuccess(confirmPasswordInput,confirmPasswordError);

    }

});

// =======================================
// Register
// =======================================

form.addEventListener("submit", async function(e){

    e.preventDefault();

    clearMessage();

    const name=nameInput.value.trim();

    const email=emailInput.value.trim();

    const phone=phoneInput.value.trim();

    const password=passwordInput.value;

    const confirmPassword=confirmPasswordInput.value;

    const selectedRole=role.value;

    const managerCode=managerCodeInput.value.trim();

    // Final Validation

    if(name.length<3){

        return showMessage("Please enter a valid full name.","error");

    }

    if(!emailRegex.test(email)){

        return showMessage("Please enter a valid email.","error");

    }

    if(!phoneRegex.test(phone)){

        return showMessage("Please enter a valid phone number.","error");

    }

    if(!passwordRegex.test(password)){

        return showMessage("Password is not strong enough.","error");

    }

    if(password!==confirmPassword){

        return showMessage("Passwords do not match.","error");

    }

    if(selectedRole==="WAREHOUSE_MANAGER"){

        if(managerCode===""){

            return showMessage("Manager Access Code is required.","error");

        }

    }

    registerBtn.classList.add("loading");

    registerBtn.innerHTML="Creating Account...";

    const user={

        name:name,

        email:email,

        phone:phone,

        password:password,

        role:selectedRole,

        managerCode:managerCode

    };

    try{

        const response=await fetch("http://localhost:8082/api/users/register",{

            method:"POST",

            headers:{

                "Content-Type":"application/json"

            },

            body:JSON.stringify(user)

        });

        const message=await response.text();

        if(response.ok){

            showMessage(message,"success");

            setTimeout(()=>{

                window.location.href="login.html";

            },1500);

        }

        else{

            showMessage(message,"error");

        }

    }

    catch(error){

        console.error(error);

        showMessage("Unable to connect to the server.","error");

    }

    finally{

        registerBtn.classList.remove("loading");

        registerBtn.innerHTML="Create Account";

    }

});