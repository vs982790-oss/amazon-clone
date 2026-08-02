
// console.log("hi there!");
// let id=setInterval(() =>{
//     console.log("Apna college");
// },2000);  
// console.log(id);
// let id2=setInterval(() =>{
//     console.log("Apna college");
// },2000);  
// console.log(id2);
const student ={
     name :"kajal",
     marks:95,
     prop:this,
     getName:function(){
        console.log(this);
        return this.name;
     },
     getMarks:()=>{
        console.log(this);
        return this.marks;
     }
};
// const a=5;