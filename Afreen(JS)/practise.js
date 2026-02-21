console.log(Math.floor(Math.random()*6+1));

let car={
    name:"Hyundai,nios",
    model:"grandi10",
    color:"red",
}
console.log(car.name);

let person={
    name:"Afreen",
    age:"17",
    city:"chennai"
}
person.city="New York";
person.country="United States";
console.log(person);

let m=prompt("enter a number for comparision");
function compare(n){
    for (let i=1;i<=(n.length-1);i++){
        if(n[i]>m){
            console.log(`the numbers from the array which are greater than ${m} are ${n[i]} `);
        }
    }
}
compare([1,2,3,4,5,6,7,8,9])

let long="";
function country(n){
    for(let i=1;i<=(n.length-1);i++){
       if( n[i].length>long.length){
        long=n[i];
       }

    }console.log(`The country with longets name among the given is ${long}`);
}
country(["Australia","Germany","United States of America"]);

let str="abcdabcdefgggh";
function getunique(str){
    let ans="";
    for(let i=0;i<str.length;i++){
        let currchar=str[i];
        if (ans.indexOf(currchar)==-1){
            ans+=currchar;
        }
    }
}getunique(str);

function generaterandom(start,end){
    let diff=end-start;
    console.log(Math.floor(Math.random()*diff)+start);
}
generaterandom(100,200);


let square=n=>{
    console.log(n**2);
}
square(4);

setInterval(
    ()=>{
        console.log("Hello World");
    },2000
)

const arrayaverage=n=>{
    let total=0;
    for(let number of n){
        total+=number;
    }
    return total/n.length;
};
let n=[1,2,3];
console.log(arrayaverage(n));

const even=v=>{
    if(n%2==0){
        console.log(`the number ${v} is even`);
    }
    else{
        console.log(`the number ${v} is odd`);
    }
}
let v=30;
console.log(even(v));

const object={
    message:"hello world",
    logmessage(){
        console.log(this.message);
    }
};
setTimeout(object.logmessage,1000);

let length=4;
function callback(){
    console.log(this.length);
}
const objects={
    length:5,
    method(callback){
        callback();
    },
};

objects.method(callback,1,2);

//array methods practise questions
let array=[1,2,3,4,5];

let before=array.map((el)=>{
    return el**2
})
let after=before.reduce((a,b)=>{
    return a+b;
});
let average=after/(array.length)
console.log(average);

let plus=array.map((el)=>{
    return el+5;
});
console.log(plus);

let array2=["Afreen","Afizah","Razia","karim"];
let newarray=array2.map((el)=>{
    return el.toUpperCase();
});
console.log(newarray);

let obj1={
    apple:"red",
    grapes:"green",
    orange:"orange",
    banana:"yellow"
}
let obj2={
    kiwi:"brown",
    guava:"green",
    lichi:"red"
}
let combo={...obj1,...obj2};
console.log(combo);

let button=document.createElement('button');
let input=document.createElement('p');
input.innerText="Click me";
button.appendChild(input);
document.querySelector("body").append(button);

button.setAttribute("id","btn");
input.setAttribute("placeholder","username");

let h1=document.createElement('h1');
h1.innerHTML="<u>DOM practise</u>";
h1.classList.add("h1");
document.querySelector('body').append(h1);

let p=document.createElement('p');
p.innerHTML="Apna Colleg <b>Delta</b> Practise";
document.querySelector('body').append(p);



