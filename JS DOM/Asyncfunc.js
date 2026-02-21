//this async functin generally returns  a promise that is either fulfiled or rejected
async function greet(){
    throw "error..brain not braining"
    return "heloo";
}

greet()//this then na catch statemnets are applied in the promises
   .then((result)=>{
    console.log("Promise was resiolved")
    console.log("result was: ",result);//this will be executed if thre is no error in the code
   })
   .catch((error)=>{
    console.log("Promise was rejected with error: ",error)
   })//this will be executed if there is some error in the code either thrown or natura


//Await function pauses the exceution of its surroundings async function until the promise is resolved or rejected

function getnumber(){
    return new Promise((resolve,reject)=>{
        setTimeout(()=>{
            let num=Math.floor(Math.random()*10)+1
            console.log(num);
            resolve();
        },1000);
    });
}

//this is the code hen there is no error in the code
async function demo (){
    await getnumber();
    await getnumber();
    await getnumber();//unless the previous function will nto get executed completely 
    //the next function will not execute...so we use await function only possible in async function 
};

//but wut if there is error in any one of the line then it migth hinder the remaing flow of execution hence
//we use try and catch method
 
async function demos(){
    try{
        await getnumber();
        await getnumber();
        await getnumber();
    }catch(err){
        console.log("error cought");
        console.log(err);
    }
}//we basically right the code whch we think might give an error in try module and if w eencounter any error 
//then we will the next action in catch module


