let arr = [9,8,7,6,5,4,3,2,1]
j=arr.length-1
for(let i=0; i<arr.length/2; i++){
    let temp = arr[i]
    arr[i] = arr[j]
    arr[j] = temp
    j--;
}
console.log(arr);
