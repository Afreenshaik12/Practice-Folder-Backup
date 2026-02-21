// let jsondata='{"fact":"Unlike other cats, lions have a tuft of hair at the end of their tails.","length":71}'
// console.log(typeof(jsondata));
// let valid_response=JSON.parse(jsondata);
// console.log(valid_response);
// console.log(typeof(valid_response));
// // parse basically converts all the json data into a object with string and int data type

// // stringify basically does the opp of parse object
// let student={
//     name:"afreen",
//     age:17,
//     marks:92
// };
// console.log(typeof(student));
// let valid_response_1=JSON.stringify(student);
// console.log(valid_response_1);
// console.log(typeof(valid_response_1));
  
// //creating our own request

// let url="https://catfact.ninja/fact";

// fetch(url)
// .then((response)=>{
//     console.log(response);
//     response.json().then((data)=>{
//         console.log(data);
//         console.log(data.fact);//only fact will be printed in the form of string
//         console.log(data.length);//only the length of the fact string will be printed
//     });
// })
// .catch((error)=>{
//     console.log(error);
// })

// let url2="https://catfact.ninja/fact";

// async function getfacts() {
//     try{
//         let res= await fetch(url2);
//         let data = await res.json();
//         console.log(data.fact);
//     }catch(error){
//         console.log(error);
//     }
    
// }

//Random cat fact Generation
let btn=document.querySelector(".cat");
let p=document.querySelector("#result");

btn.addEventListener("click",async ()=>{
    let fact=await getfacts();
    console.log("new cat fact has been added")
    p.innerText=fact;
})

let url="https://catfact.ninja/fact";

async function getfacts(){
    try {
        let res=await axios.get(url);
        return res.data.fact;
    }catch(error){
        console.log("error-",error);
        return "No fact found";
    }
}

//Random dog image generation
let url2="https://dog.ceo/api/breeds/image/random";

let btn2=document.querySelector(".dog");
let img=document.querySelector("#result2");

btn2.addEventListener("click",async()=>{
    let link= await getimage();
    img.setAttribute("src",link)

});

async function getimage(){
    try{
        let res=await axios.get(url2);
        return res.data.message;
    }catch(error){
        console.log("error-",error);
        return "NO image found";
    }
};