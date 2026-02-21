let p=document.querySelector("p");
p.addEventListener("click",function(){
    console.log("Paragargh got clicked");
})

let div=document.querySelector(".box");
div.addEventListener("mouseenter",function(){
console.log("Mouse inside the box");
})

let btn=document.querySelector("button");
btn.addEventListener("click",function(){
    console.log(this);
    console.log(this.innerText);
    console.log(this.style.backgroundColor="cornflowerblue");

})

//keyword event
btn.addEventListener("click",function(event) {
    console.log(event);
    console.log("button Clicked");
});

//to print the key and code of the key thta has been preesed in the keyboard
//let input=document.querySelector(".trial1");
//input.addEventListener("keydown",function(){
    //console.log("The key was pressed");
    //console.log("key=",event.key);
    //console.log("code=",event.code);
//})

let input=document.querySelector("input");
input.addEventListener("keydown",function(event){
    console.log("code=",event.code);
    if(event.code=="ArrowUp"){//code="KeyU"
        console.log("Character moves upward");
    }
    else if(
        event.code=="KeyD"){
        console.log("Character moves Downward");
    }
    else if(event.code=="ArrowRight"){//code="KeyR"
        console.log("Character moves rightward");
    }
    else if(event.code=="ArrowLeft"){//code="KeyL"
        console.log("Character moves leftward");
    }
});
console.dir(input);
console.log(input.value);//this basically returns the value given in the placeholder

//let form=document.querySelector("form");
//form.addEventListener("submit",function(event){
    //event.preventDefault();
//});

//let user=document.querySelector("#user");
//user.addEventListener("change",function(){
    //console.log("input changed");
    //console.log("final value=",this.value);
//})

let input3=document.querySelector("#text");
input3.addEventListener("input",function(){
    console.log(input.value);
    p.innerText=input3.value;
    
});