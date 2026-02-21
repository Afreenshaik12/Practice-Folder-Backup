//function to print poem using functions.
function poem(){
    console.log("Twinkle, twinkle, little star⭐, How I wonder what you are! Up above the world 🌍so high,Like a diamond 💎in the sky🌃.")
}
poem();

//function to roll dice and get numbers between 1-6
function dice(){
    console.log(Math.floor(Math.random()*6+1));
}
dice();

function printinfo(name,age,height,weight){
    console.log(`${name} is ${age} yrs old weighing ${weight} of height ${height}`)
}
printinfo("afreen",17,162,67);
printinfo("Afizah",14)
printinfo("razia",153)//here I have given the name and height but according the order the name should come first and then the age so the entire sentence is screwed up😂

function sum(a,b){
    console.log(`sum of ${a} and ${b} is ${a+b}`);
}
sum(794,58)

function avg(a,b,c){
    console.log(`the average of three numbers is ${(a,b,c)/3}`);
}
avg(12,9,2007);

function table(a){
    for(let i=a;i<=a*10;i+=a){
        console.log(`${a} * ${i}=${a*i}`);
    }
}
table(2);

function keyword(){
    console.log("hello1");
    console.log("hello2");
    return;
    console.log("hello3");
    console.log("hello4");//both of these will not be returned cause the return lkeyword will end the 
                        //execution and move onto the next step
}
keyword();

let initialsum=0;
function math(n){
    for(let i=1;i<=n;i++){
        initialsum+=i;
    }   
    console.log(`the sum of ${n} natural numbers is ${initialsum}`); 
}
math(10);

let initialstr="";
function str(n){
    for(let i=0;i<=(n.length-1);i++){
        initialstr=initialstr+" "+ n[i]+" ";
    }
    console.log(initialstr);
}
str(["Twinkle","Twinkle","little","star","⭐"]);


//Function Scope
let sums=54;//Global Scope
function calsum(a,b){
    let sum=a+b;//Function Scope
    console.log(sum);
}
calsum(1,3);
console.log(sums);

//Block Scope
function outerscope(){
    let x=5;
    let y=6;
    function innerscope(){
        console.log(x);
        let z=10;
    };
    //console.log(z );will give error cause the vice versa wont work
    innerscope();
}

let greet="hello";
function changeGreet(){
    let greet="Namaste";
    console.log(greet);
    function innergreet(){
        console.log(greet);
    }
}
console.log(greet);
changeGreet();

//Function Expression
const sumer=function(a,b){
    return a+b;
}
sumer(1,2);

let hello=function(){
    console.log("good morning");
}
hello();

hello="Welcome!!!";
//hello();not a function anymore

//Higher Order function
function welcome(func,b){//higher order function
    for(let i=1;i<=b;i++){
        func();
    }
}

let greets=function(){
    console.log("Hello!!!");
}

welcome(greets,200);
welcome(function(){console.log("Namaste")},100);


//higher order function
function oddorevenfactory(request){
    if(request=="odd"){
        let odd=function(n){
        console.log(!(n%2==0));
    }
        return odd;
    }
    else if(request=="even"){
        let even=function(n){
        console.log(n%2==0);
    }
        return even;
    }
    else{
        console.log("Wrong request!");
    }
}

//Methods
const calculator={
    num:55,
    add:function(a,b){
        return a+b;
    },
    sub:function(a,b){
        return a-b;
    },
    mul: function(a,b){
        return a*b;
    },
};

//methods shorthand
const calcie={
    add(a,b){
        return a+b;
    },
    sub(a,b){
        return a-b;
    }
}




