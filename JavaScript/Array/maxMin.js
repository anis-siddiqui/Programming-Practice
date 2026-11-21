let arr = [2,3,1,2,3,4,55,6,77,4,7,55,77,99,4,2]
let max = arr[0]
let min = arr[0]
arr.forEach(function(val){
    if(val>max){
        max=val
    }
    if(val<min){
        min=val
    }
})
console.log(`Max: ${max} Min: ${min}`)
