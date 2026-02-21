let h1=document.querySelector("h1");

function changecolor(colorgiven,delay,nxtcolor){
    setTimeout(() => {
        h1.style.color=colorgiven;
    }, delay);
}

changecolor("red",1000,()=>{
    changecolor("yellow",1000,()=>{
        changecolor("green",1000,()=>{
            changecolor("blue",1000,()=>{
                changecolor("violet",1000)
            })
        })
    })
});
//callback nesting -> "CALLBACK HELL" and there are many ways (promising) in order to overcome this probs


function savedata(data,success,failure){
    let internetSpeed=Math.floor(Math.random()*10+1);
    if (internetSpeed>4){
        success();
    }
    else 
        {
        failure();
    }
}

//now if we use promises to write the above function in order to have a detailed info abt the data
function SaveData(data){
    return new Promise((resolve,reject)=>{
        let internetSpeed=Math.floor(Math.random()*10)+1;
        if (internetSpeed>4){
            resolve("success: data was saved");
        }else{
            reject("failure:Weak connections");
        }
    });
}

let request=SaveData("Afreen");//req=promise object
console.log(request);
request.then(()=>{
    console.log("Hurray!!!promise was fulfilled")
})
.catch(()=>{
    console.log("Oops!!!promise was rejected");
})//if then and catch is not given then it would've shown an error rather shoeing that the function has failed
//since we r using then and catch instead showing error it will show the msg that we give to be shown

//promise chain:
SaveData("Apna College").then(()=>{
    console.log("data1 saved");
    return SaveData("Heloo world!!");
})
.then(()=>{
    console.log("Data2 saved");
    return SaveData("Afreen Shaik");
})
.then(()=>{
    console.log("Data3 saved");
})
.catch(()=>{
    console.log("promise was rejected");

})

//if the above case was written in such a way that :
SaveData("Apna College").then(()=>{
    console.log("Data1 saved");
    SaveData("heloo world").then(()=>{
        console.log("data2 saved");
    })
}).catch(()=>{
    console.log("Promise was rejected");
});
//the above programme will lead to error if the data2 promise was rejected
//and that is y we use chain promise to avoid such errors.
 