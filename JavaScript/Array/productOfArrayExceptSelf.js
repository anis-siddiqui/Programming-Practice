// Without prefix sum
let arr = [1, 2, 3, 4]
let ans = []
let total = 1
arr.forEach(function(val){
    total*=val
})
for(let i=0; i<arr.length; i++){
    let num = total/arr[i]
    ans.push(num)
}
console.log(ans);

// With prefix sum
let arr2 = [1, 2, 3, 4]
let ans2 = []
let prefix = 1
arr2.forEach(function(val){
    ans2.push(prefix)
    prefix=prefix*val
})

let suffix = 1
for(let i=ans2.length-1; i>=0; i--){
    ans2[i] = ans2[i]*suffix
    suffix = suffix*arr2[i]
}
console.log(ans2);
