console.log("before if statement");
let age=17;
if(age>=18){
    console.log("you are eligible to vote")
};
if(age!=0){
    console.log(age*2)
};
console.log("after if statement");
let name="afreen";
if(name.length=6){
    console.log(`Welcome ${name}`)
}
if(name.length=7){
    console.log( `I'm afraid u r not eligigble for the party ${name}`)
}

console.log("******nect parctise question******")
let color="red";
if(color=="red"){
    console.log("Stop");
}
 else if(color=="yellow"){
    console.log("get ready to start your ride");
}
 else if(color=="green"){
    console.log("you can go");
}
console.log("*****else if*******");
if(name=="razia"){
    console.log(`Hurray!!!! Welcome to our team ${name} `);
}
else if(name=="afreen"){
    console.log(`Hurray!!!! Welcome to our team ${name}`);
}

let names="afizah";
if(names=="afreen"){
    console.log(`welcome on borad ${name}`);
}

else{
    console.log(`welcome on board!!!! ${names}`)
}

console.log("*******practise Q2*****");
let popcornsize="L";
if(popcornsize=="XL"){
    console.log(`Price is Rs. 250`);
}
else if(popcornsize=="L"){
    console.log("Price id Rs.200");
}
else if(popcornsize=="M"){
    console.log("Price id Rs.100");
}
else if(popcornsize=="S"){
    console.log("Price id Rs.50");
}

let marks=92;
if (marks>=33){
    console.log("Pass");
    if(marks>=80){console.log("Outstanding Performence!!!!!🫡");}
    else{console.log("Nice!!, but try harder next time👍");}
}
else{
    console.log("Better Luck next time!");
}
console.log("*****logical operators*****");
let applicant="Afreen";
let applicationNo=120907;
if((applicant=="Afreen")&&(applicationNo!=120907)){
    console.log("You are not entered in our records,pls heck again");
}
else if((applicant=="Afreen")&&(applicationNo==120907)){
    console.log("hello!!!,we are glad to invite you to our board")
};

let go="watson";
let boss="yes";
if((go=="watson")||(boss=="no")){
    console.log("you may enter the room of shortlisted");
}

let percentage=92;
if(!(percentage<33)){
        console.log("you are Qualified with your marks")
    }

if((percentage>80 && percentage <=100)|| !false){
    console.log("Pass");
}

let string="karim";
if((string[0]=="a")&&(string.length>3)){
    console.log(`${string} is a Bad String`);
}
else{
    console.log(`${string} is a Good string`);
}

let num=12;
if((num%3===0)&&(num+1==15)||(num-1==11)){
    console.log("safe");
}
else{
    console.log("unsafe");
}

let vary="";//try giving some space for the variable you will see the diff
if(vary){
    console.log("string is empty");
}
else{
    console.log("string is not empty")
}//sice empty space is condidered false value if didnot get executed

let colour ="pink";
switch(colour){
    case "red":
        console.log("stop");
        break;
    case "yellow":
        console.log("slow down");
        break;//if break not applied;if the condition is true then all the remaining conditions will be true
    case "green":
        console.log("Go");
        break;
    default://it works more like else if all the above cond id false then this will be executed
        console.log("brolen light");
}

let day=7;
switch(day){
    case 1:
        console.log("Monday");
        break;
    case 2:
        console.log("Tuesday");
        break;
    case 3:
        console.log("Wednesday");
        break;
    case 4:
        console.log("Thursday");
        break;
    case 5:
        console.log("Friday");
        break;
    case 6:
        console.log("Saturday");
        break;
    case 7:
        console.log("Sunday");
        break;    
}

//let firstname=prompt("Enter first name:");
//let lastname=prompt("Enter your lastname");
//alert("Welcome"+" "+firstname+" "+lastname+"!");

let number=20;
if(number%10==0){
    console.log("Good");
}
else{
    console.log("Bad");
}

//let urname=prompt("Enter your name:");
//let urage=prompt("Enter your age:");
//let alerting=alert(`${urname} is ${urage} years old.`)

let quarter="3";
switch(quarter){
    case "1":
        console.log(`January,February,March`);
        break;
    case "2":
        console.log(`April,May,June`);
        break;
    case "3":
        console.log(`July,August,September`);
        break;
    case "4":
        console.log(`October,November,December`)
    default:
        console.log("The months are over hereafter.")
}


let sentence="Sumaiya";
if(((sentence[0]=="a")||(sentence[0]=="A"))&&(sentence.length>5)){
    console.log("Golden String");
}
else{
    console.log("Not a Golden String");
}

let a=10;
let b=20;
let c=5;
if((a>b)&&(a>c)){
    console.log(`${a} is the largest of all the three numbers.`);
}
else if((b>a)&&(b>c)){
    console.log(`${b} is the largest number of all the three numbers.`);
}
else{
    console.log(`${c} is the largest number of all the three numbers.`);
}

let firstno="32";
let secndno="47852";
if(firstno[firstno.length-1]==secndno[secndno.length-1]){
    console.log(`both the given numbers end with ${firstno[firstno.length-1]}`);
}
else{
    console.log("numbers don't have the same last digit")
}

console.log("********string methods****");

let msg="    heloooo      ";//if u print msg u will get hello with the spaces
let newmsg=msg.trim();//but if u print newmsg u will get hello with removed spaces since strings are immutable
console.log(newmsg);


let student="Afreen";
console.log(student.toUpperCase());
console.log(student.toLowerCase());

let str="ilovecoding";
console.log(str.indexOf("love"));
console.log(str.indexOf("j"));
console.log(str.indexOf("o"));

console.log(msg.trim().toUpperCase());
console.log(msg.trim().toLowerCase());

console.log(str.slice(1,5));
console.log(str.slice(1,11));

console.log(str.replace("love","do"));
console.log(str.replace("o","f"));

let mesg="help!";
console.log(mesg.trim().toUpperCase);

let namess="ApnaCollege";
console.log(namess.slice(4,9));
console.log(namess.indexOf("na"));
console.log(namess.replace("Apna","Our"));

let nums=[2,4,6,8];
let info=["afreen",17,92.4];
console.log(info[2]);
info[0]='afizah';
console.log(info);
console.log(info[0][5]);
info[10]="razia";
console.log(info);

let cars=["audi","suv","bmw","hundai"];
cars.push("maruthi");
console.log(cars);
cars.pop();
console.log(cars);
cars.unshift("ferrai");
console.log(cars);
console.log(cars.shift());

let followers=["a",'b',"c"];
let blocked=followers.shift();
console.log(blocked);
console.log(followers);

let start=["january","july","march","august"];
start[0]="july";
start[1]="june";
final=start;
console.log(final);

let primary=["yellow","orange","red","blue"];
let index=primary.indexOf("red");
console.log(index);
let index2=primary.indexOf("green");
console.log(index2);

secondary=["violet","indigo","green"];
let rainbow=primary.concat(secondary);
console.log(rainbow);

let reverse=rainbow.reverse();
console.log(reverse);

console.log(rainbow.slice(1,5));
console.log(rainbow.slice(-2));
console.log(rainbow.slice(10));

rainbow.splice(6);
rainbow.splice(0,1);
rainbow.splice(0,1,"lavender");//after green has been removed the zero index will be occupied by indigo so it will delelte that first and adds the lavender.
console.log(rainbow);
rainbow.splice(2,2);
console.log(rainbow);

let starts=["january","july","march","august"];
starts.splice(0,2,"july","june");
finals=starts;
console.log(finals);

let ml=["c","c++","html","javascript","python","java","c#","sql"]
ml.reverse();
console.log(ml);
let javascript=ml.indexOf("javascript");
console.log(javascript);

let arr=["a","b","c","d"];
let arrcopy=arr;//they both have same refernce address with two diff refernce variable.
console.log(arr==arrcopy);
console.log(arrcopy);
//also whatever changes occured in the arr will be changed in arrcopy this is possible only when u equate them with a = sign.

const g=10;// u will get a error if try to change.
const arrr=[1,2,3,4];
//arrr=cars(will lead to a error)

let numss=[[1,2],[3,4],[5,6],[7,8]];
numss[1]=[1,2];
console.log(numss);
console.log(numss[3]);
console.log(numss[2][1]);
console.log(numss[3][2]);
console.log(numss[4]);





