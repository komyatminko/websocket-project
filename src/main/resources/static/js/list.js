var socket = new WebSocket("ws://localhost:8080/list");

socket.onopen = function() {
	console.log("Connected to WebSocket server.");
};

socket.onmessage = function(event) {
	
	let infoTag = document.getElementById("info");
	let btns = document.querySelectorAll("button");
	let checkBoxs = document.querySelectorAll(".form-check-input");
	
	infoTag.classList.add("alert", "alert-info", "w-100");
	infoTag.innerText = event.data;
	
	if(event.data.includes("already accessing")){
		btns.forEach(btn => btn.classList.add("disabled"))
		checkBoxs.forEach(checkBox => checkBox.classList.add("disabled"));
	}
	
	if(event.data.includes("can access")){
		btns.forEach(btn => btn.classList.remove("disabled"))
		checkBoxs.forEach(checkBox => checkBox.classList.remove("disabled"));
	}
	
};

socket.onclose = function() {
	console.log("Connection closed.");
};