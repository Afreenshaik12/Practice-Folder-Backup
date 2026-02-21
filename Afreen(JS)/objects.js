const twitter={
    username:"@afreenshaik",
    content:"this is my #first post",
    likes:150,
    repost:5,
    tags:["apna college","@delta"]
};

console.log(twitter.likes);
console.log(twitter["likes"]);
//both of the above methods can be used to print a specific valu using pair
console.log(twitter.username[0]);

const info={
    name:"afreen",
    age:17,
    marks:92.4,
    city:"delhi"
};
info.city="mumbai";
info.gender="female";
info.marks="A+";
info.hobbies="art";
delete info.hobbies;
console.log(info);

const classinfo={
    afreen:{
        grade:"A+",
        city:"chennai"
    },
    afizah:{
        grade:"A+",
        city:"tenali",
    }
}
console.log(classinfo.afreen)
console.log(classinfo.afizah.city);

const students=[
    {name:"afreen",
        grade:"A+",
        city:"chennai"
    },
    {name:"afizah",
        grade:"A-",
        city:"chennai"
    },
    {
        name:"razia",
        grade:"F-",
        city:"tenali",
    },
]
console.log(students[0]);
console.log(students[1].name);
console.log(students[2].city[0]);

let num=Math.random();
num=num*10;
let number=Math.floor(num);
console.log(number);

//more simply:
console.log(Math.floor(Math.random()*10));//a number will be generated between 0-9
console.log(Math.floor(Math.random()*10+1));//a number will be generated between 1-10

console.log(Math.floor(Math.random()*100+1));

console.log(Math.floor(Math.random()*5));

//Guessing Game
const max=prompt("Enter a max number:");
const random=Math.floor((Math.random()*max)+1);
let guess=prompt("enter the number you guess:");
console.log(random);//I have given this to cross check my programme
while(true){
    if(guess=="quit"){
       console.log("user Quit");
       break; 
    }
    if(guess==random){
        console.log("You have won the game,Congratss!!!")
        break;
    }
    else{
       guess= prompt("Your guess was wrong, pls try again");
    }
}

