let todo=[];
let req=prompt("pls enter your request");
while(true){
    if(req=="quit"){
        console.log("quting app");
        break;
    }
    if(req=="list"){
        console.log("__________");
        for(task of todo){
            console.log(task)
        }
        console.log("________");
    }else if(req=="add"){
        let ask=prompt("pls enter the task that u want to add");
        todo.push(task);
        console.log("task added");
    }
    let req=prompt("pls enter your request");
}