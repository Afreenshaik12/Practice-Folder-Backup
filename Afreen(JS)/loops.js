for(let i=1;i<=5;i+=2){
    console.log(i)
}
console.log("the odd numbers between 1 and 15");
for(let i=1;i<=15;i+=2){
    console.log(` ${i}`);
}

console.log("the even numbers between 1 and 15");
for(let i=2;i<=10;i+=2){
    console.log(i);
}

console.log("the multiplication table of 5");
for(let i=5;i<=50;i+=5){
    console.log(i)
}

console.log("multiplication table for the number taken from prompt")
let n=prompt("enter your number:");//prompt always takes the value in the form of the string.
n=parseInt(n);
for(let i=n;i<=(n*10);i+=n){
    console.log(i);
}

console.log("nested loop")
for(let i=1;i<=3;i++){
    console.log(`outer loop ${i}`)
    for(let j=1;j<=3;j++){
        console.log(`${j}`);
    }
}

console.log("now stydying loop using while loop!!!")
let i=1;
while(i<=5){
    console.log(i);
    i++;
}

console.log("odd numbers");
let f=1;
while(f<=10){
    console.log(f);
    f+=2;
}

console.log("Even numbers");
let j=2;
while(j<=10){
    console.log(j);
    j+=2;
}

//this below method is gud but using break keyword it is much more liable
const movie="f2";
let guess=prompt("guess my fav movie to win this game:");
while((guess!=movie)&&(guess!="quit")){
    guess = prompt("wrong guess.please try again");
}
if(guess == movie){
    console.log("Congrats!!!!! You won the Game👍");
}


let x=1;
while(x<=6){
    if(x==3){
        console.log('the loop has ended over here')
        break//it will break the loop rught when the if condition is satisfied.

    }
    console.log(x);
    x++;
}

console.log("let's print the fruits!!!!");
let fruits=["mango","apple","banana","litchi","orange"];
fruits.push("pineapple");
for(let g=0;g<fruits.length;g++){
    console.log(g,fruits[g]);
}

let heroes=[["ironmam","spiderman","thor"],["superman","wonder women","flash"]];
for(let i=0;i<heroes.length;i++){
    console.log(i,heroes[i]);//outer array
    for(let j=0;j< heroes[i].length;j++){
        console.log(`j=${j},${heroes[i][j]}`)//inner array..
    }
}

let student=[["afreen",92],["afizah",100],["razia",100],["karim",100]];
for(let i=0;i<student.length;i++){
    console.log(i,student[i]);
    for(let j=0;j<student[i].lenght;j++){
        console.log(`j=$[j],student[i][j]`);
    }
}

console.log("FOR OF loop");
let fruitss=["mango","apple","banana","litchi","orange"];
for (fruit of fruitss){
    console.log(fruit);
}

console.log(" ");
for(char of heroes){
    for(chars of char){
        console.log(chars);
    }
}
