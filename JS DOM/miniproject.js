//in this que we have used event bubbling ad delegation that is to 
// apply something in common we can simple apply it on the parent element
let btn=document.querySelector("button");
let ul=document.querySelector("ul");
let inp=document.querySelector("input");

btn.addEventListener("click",function(){
    let item=document.createElement("li");
    item.innerText=inp.value;

    let delbtn=document.createElement("button");
    delbtn.innerText="delete";
    delbtn.classList.add("delete");

    item.appendChild(delbtn);
    ul.appendChild(item);
    inp.value="";  
});

ul.addEventListener("click",function(event){//here if we don't use ul and
//  write li it will be applied only on the already prsent elements and not on the one which r newly added
    if (event.target.nodeName=="BUTTON"){
        let listitem=event.target.parentElement;
        listitem.remove();

    }
})

