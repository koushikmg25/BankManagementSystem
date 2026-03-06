let queue = [];

function addCustomer(){

let name = document.getElementById("name").value;
let balance = parseFloat(document.getElementById("balance").value);

queue.push({name:name,balance:balance});

displayQueue();
}

function deposit(){

if(queue.length==0) return;

let amount = parseFloat(document.getElementById("amount").value);

queue[0].balance += amount;

displayQueue();
}

function withdraw(){

if(queue.length==0) return;

let amount = parseFloat(document.getElementById("amount").value);

if(amount <= queue[0].balance){
queue[0].balance -= amount;
}

displayQueue();
}

function serve(){

queue.shift();

displayQueue();
}
function loan(){

if(queue.length==0)return;

let amount=parseFloat(document.getElementById("amount").value);

alert("Loan approved for ₹"+amount+" to "+queue[0].name);

document.getElementById("amount").value="";
}

function fd(){

if(queue.length==0)return;

let amount=parseFloat(document.getElementById("amount").value);

let maturity=amount*1.06;

alert("FD created. Maturity amount: ₹"+maturity.toFixed(2));

document.getElementById("amount").value="";
}

function sip(){

if(queue.length==0)return;

let amount=parseFloat(document.getElementById("amount").value);

let total=amount*12;

alert("SIP started. Yearly investment: ₹"+total);

document.getElementById("amount").value="";
}
function displayQueue(){

let text="";

for(let i=0;i<queue.length;i++){

text += "👤 "+queue[i].name +
" | Balance: ₹"+queue[i].balance + "<br>";

}

document.getElementById("queue").innerHTML = text;
}