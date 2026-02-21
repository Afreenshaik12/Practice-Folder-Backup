const student={
    name:"afreen",
    age:23,
    eng:93,
    math:94,
    phy:91,
    getavg(){
        let avg=(this.eng+this.math+this.phy)/3;
        console.log(`${this.name} got avg marks=${avg}`);
    }
};
student.getavg();

function getavg(){
    console.log(this);
}

console.log("hello1");
console.log("hello1");
try{
    console.log(a);
}catch(error){
    console.log("variable a doesn't exist");
    console.log(error);//this is used to print the type of error we r coming across
}
console.log("hello2");
console.log("hello2");

//using the arrow function
const sum=(a,b)=>{
    console.log(a+b);
}
sum(2,3);
//without using the arrow function
function sums(a,b){
    console.log(a+b);
}
sums(2,3);
//the above two suntax is to compare both of them

const pow=(a,b)=>(
    a**b
);

console.log("Hi There!!");
setTimeout(()=>{
    console.log("Apna College");},
       5000
);
console.log("welcome to");

setInterval(
    ()=>{
        console.log("Shaik");
    },2000
)

let id=setInterval(
    ()=>{
        console.log("afreen");
    },3000
)
console.log(id);
clearInterval(id)

const stu={
    name:"Afizah",
    marks:95,
    prop:this,//global scope
    getname:function (){
        console.log(this);
        return this.name;
    },
    getmarks:()=>{
        console.log(this);
        return this.marks;
    }
};
//in the getmarks case we will get undefined as result because it will not try to get the value
//from the stu object instead from the window object which is the parent object of all
//since there si no key og marks in wnidow we will be getting undefined as result
//it will be using lexical scope over here.  

let fruits={
    apple:1,
    banana:2,
    orange:3,
    getinfo1:function(){
        setTimeout(() => {//here since it is array function it will look for parent call which is fruits over here
            console.log(this);
        }, 2000);
    },
    getinfo2:function(){//this case since timeout is defaullt function in windows it will give window object
        setTimeout(function() {
            console.log(this);
        }, 2000);
    }
}

let arr=[1,2,3,4,5];
let print=function(el){
    console.log(el+"@");
}
arr.forEach(print);//basically means that every element of the arr ,the print function should be applied

let arrs=[{
    name:"afreen",
    age:17
},{
    name:"afizah",
    age:14
},
{
    name:"razia",
    age:42,
}]

arrs.forEach((student)=>{
    console.log(student.name);
});


let num=[1,2,3,4];
let double=num.map((el)=>{
    return el*2;
})

let students=[{
    name:"afreen",
    marks:92
},{
    name:"afizah",
    marks:100,
},{
    name:"razia",
    marks:94.4,
}]
let cgpa=students.map((el)=>{
    return el.marks/10;
})

let nums=[1,2,3,4,5,6,7];
let ans=nums.filter((el)=>{
    return el%2!=0;//adds only those elements which are satisfyign the condition guven in the return statement
})

let every=[2,4,6,8].every((el)=>el%2==0);
console.log(every);//even if one el is not satisfying the conditon then it will return false irrespective of how many evnr other elemnets are true

let some=[2,3,5].some((el)=>el%2==0);//eventhough we have only 1 true condition yet it returns true just like OR logical operator
console.log(some);

let number=[1,2,3,4].reduce((res,el)=>(res+el));
console.log(number);

let strings=["afreen","afizah","razia","karim"].reduce((a,b)=>{
    console.log(a);
    return a+b;
})
console.log(strings);

console.log([1,2,3,4,5].reduce((res,el)=>{
    console.log(res);
    return res*el;
}));

let digits=[12,2,14,5,16,80,1];

console.log(digits.reduce((max,el)=>{
    if(max < el){//to find max or min all u have to do change the greater or less than symbol
        return el;
    }
    else{
        return max;
    }
}))

console.log(digits.reduce((min,el)=>{
    if(min > el){
        return el;
    }
    else{
        return min;
    }
}));

console.log([10,20,30,50].every((el)=>el%10==0));

//default parameters
function suming(a,b=2){
    console.log(a+b);
};
suming(5);
sum(5,4)//default value can also be changed when u r calling the function

let arrays=[0,2,3,4,5,6,7,8]
console.log(Math.min(...arrays));
console.log(...arrays);

let clgs="afreen";
let newarray=[...clgs];
console.log(newarray);

let odd=[1,3,5,7,9];
let even=[2,4,6,8,10];
let listofnumbers=[...odd,...even];
console.log(listofnumbers);

let data={
    email:"vincenzo@gmail.com",
    psswd:"cassano",
}
const datacopy={...data,id:"123", }

let arrow=[1,2,3,4,5];
let obj1=[...arrow];//the indexes in the array will be taken as the key and values of array as the values of object

function adding(...args){
    for(let i=0;i<=args.length;i++){
        console.log("you gave us:",args[i]);
    }
}

function min(a,b,c,d){
    console.log(arguments);
    console.log(arguments.length);
}

let charac=["tony","bruce","peter","steve","loki","holland","tom","cruise"];
let [winner,runnerup,...others]=charac;//since we used (...others) that means we are declaring whatever is left will come under others

const studentdetail={
    name:"afreen",
    age:17,
    class:"Btech",
    subjects:["EEE","physics","maths","english","cse"],
    username:"afreen@1209",
    password:"abcd",
    city:"Tamil Nadu",
}

let {username:user,city="Andhra Pradesh",district:place="Chennai"}=studentdetail;



