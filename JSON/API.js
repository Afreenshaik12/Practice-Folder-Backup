// //basically returns the final value in the format of an object just 
// //just like that in json format
// const url = "https://icanhazdadjoke.com/";
// async function getjokes(){
//     try{
//         const config = {headers: {Accept:"application/json"}};
//         let res=await axios.get(url,config);
//         console.log(res.data);
//     }catch(error){
//         console.log(error);
//     }
// };

//Axios updating query strings example name:India
let url1="http://universities.hipolabs.com/search?name=";

let country="nepal";
async function getclgs(){
    try{
        let res=await axios.get(url1+country);
        console.log(res.data);
    }catch(error){
        console.log("error is occuring");
    }
}
