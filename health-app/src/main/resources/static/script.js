function registerUser(){

let user = {
name: document.getElementById("name").value,
age: document.getElementById("age").value,
gender: document.getElementById("gender").value,
weight: document.getElementById("weight").value,
height: document.getElementById("height").value,
email: document.getElementById("email").value,
password: document.getElementById("password").value
};

fetch("/user/register",{
method:"POST",
headers:{
"Content-Type":"application/json"
},
body:JSON.stringify(user)
})
.then(res=>res.json())
.then(data=>{
alert("Registered Successfully");
window.location="/login.html";
});
}

function loadDashboard(){

let id = localStorage.getItem("userId");

fetch("/user/dashboard/" + id + "/moderate/loss")
.then(res=>res.json())
.then(data=>{

document.getElementById("dashboardData").innerHTML =
"Name: " + data.name + "<br><br>" +
"BMI: " + data.BMI + "<br><br>" +
"BMR: " + data.BMR + "<br><br>" +
"Target Calories: " + data.targetCalories + "<br><br>" +
"Consumed Calories: " + data.consumedCalories + "<br><br>" +
"Remaining Calories: " + data.remainingCalories;

});
}

function addWater(){

let id = localStorage.getItem("userId");

fetch("/user/water/" + id + "/2",{
method:"POST"
})
.then(res=>res.text())
.then(alert);
}

function addWorkout(){
fetch("/user/workout/1/walking/30",{
method:"POST"
})
.then(res=>res.text())
.then(data=>{
alert(data);
});
}

function addFood(){

let id = localStorage.getItem("userId");

fetch("/user/eat/" + id + "/idli",{
method:"POST"
})
.then(res=>res.text())
.then(alert);
}

function checkProgress(){

fetch("/user/progress/1")
.then(res=>res.json())
.then(data=>{

let target = data.TargetCalories;
let consumed = data.ConsumedCalories;

let percent = (consumed / target) * 100;
if(percent > 100) percent = 100;

document.getElementById("result").innerHTML =
"Consumed: " + consumed + " / " + target;

document.getElementById("calBar").style.width = percent + "%";
document.getElementById("calBar").innerHTML = Math.round(percent)+"%";

document.getElementById("waterBar").style.width = "66%";
document.getElementById("waterBar").innerHTML = "2L / 3L";

document.getElementById("workBar").style.width = "50%";
document.getElementById("workBar").innerHTML = "30 mins";

});
}
function loadWeightChart(){

fetch("/user/weight-history/1")
.then(res => res.json())
.then(data => {

let labels = [];
let weights = [];

data.forEach(item => {
labels.push(item.date);
weights.push(item.weight);
});

new Chart(document.getElementById("weightChart"), {
type: "line",
data: {
labels: labels,
datasets: [{
label: "Weight (kg)",
data: weights,
fill: false,
borderWidth: 3,
tension: 0.3
}]
}
});

});
}
function login(){

let user = {
email: document.getElementById("email").value,
password: document.getElementById("password").value
};

fetch("/auth/login",{
method:"POST",
headers:{
"Content-Type":"application/json"
},
body:JSON.stringify(user)
})
.then(res=>{
if(!res.ok){
throw new Error("Invalid Login");
}
return res.json();
})
.then(data=>{

localStorage.setItem("userId", data.id);

alert("Login Successful");

window.location="/dashboard.html";

})
.catch(error=>{
alert("Login Failed");
console.log(error);
});

}
function logout(){
localStorage.clear();
window.location="/login.html";
}