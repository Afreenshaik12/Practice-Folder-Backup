//this below case is when u need to apply for a single btn for example
let btn=document.querySelector("button");
console.dir(btn);
function sayhello(){
    alert("Hello!");
}
btn.onclick=sayhello;

//to apply the onclick prop for multiple elements we use the below given
let btns=document.querySelectorAll("button");
console.dir(btns);
for(btn of btns){
    btn.onclick=saybye;//her () should not be given cause that would 
    // mean that you r calling this function straigth away and 
    // not during the the button is clicked try giving the the () for
    //  better understanding
    btn.onmouseenter=function (){  
        console.log("SAVDHAN you've entered the region of the buton")
     }
}
function saybye(){
    alert("Bye!!");
}

//using the add element listener we can add diff functions to al or single button
for(btn of btns){
    //btn.addEventListener("click",sayhello);
    btn.addEventListener("dblclick",sayname)
}

function sayname(){
    console.log("Apna College Zindabad ");
}

 