let arr = [3,4,0,5,6,0,3,5,0,2,0]
let i=0
let j=0
while(j<arr.length){
    if(arr[j]!=0){
        let temp = arr[j]
        arr[j] = arr[i]
        arr[i] = temp
        i++
    }
    j++
}
console.log(arr);
