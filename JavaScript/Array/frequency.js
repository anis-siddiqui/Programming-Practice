let arr = [3,4,4,2,2,3,4,5,4,3,5,67,7,5,44,8]
let obj = {}
arr.forEach(function(val){
    if(obj[val] == undefined){
        obj[val] = 1
    }else{
        obj[val]++
    }
})
console.log(obj);
