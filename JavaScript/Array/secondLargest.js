let array = [-10, -20, -30, -40]
let largest = array[0]
let secLargest = null
array.forEach(function(val){
    if(val>largest){
        secLargest=largest
        largest=val
    }else if(secLargest === null || val>secLargest && val<largest){
        secLargest=val
    }
})
console.log(secLargest)