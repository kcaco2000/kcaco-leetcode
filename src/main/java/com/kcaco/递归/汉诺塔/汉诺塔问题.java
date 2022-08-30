package com.kcaco.递归.汉诺塔;

//在经典汉诺塔问题中，有 3 根柱子及 N 个不同大小的穿孔圆盘，盘子可以滑入任意一根柱子。一开始，所有盘子自上而下按升序依次套在第一根柱子上(即每一个盘子只
//能放在更大的盘子上面)。移动圆盘时受到以下限制: (1) 每次只能移动一个盘子; (2) 盘子只能从柱子顶端滑出移到下一根柱子; (3) 盘子只能叠在比它大的盘
//子上。 
//
// 请编写程序，用栈将所有盘子从第一根柱子移到最后一根柱子。 
//
// 你需要原地修改栈。 
//
// 示例1: 
//
//  输入：A = [2, 1, 0], B = [], C = []
// 输出：C = [2, 1, 0]
// 
//
// 示例2: 
//
//  输入：A = [1, 0], B = [], C = []
// 输出：C = [1, 0]
// 
//
// 提示: 
//
// 
// A中盘子的数目不大于14个。 
// 
//
// Related Topics 递归 数组 👍 177 👎 0


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;

import java.util.ArrayList;
import java.util.List;

//leetcode submit region begin(Prohibit modification and deletion)
public class 汉诺塔问题 {

    /**
     * 思路：
     * n = 1 时，直接把盘子从 A 移到 C；
     * n > 1 时，
     *      先把上面 n - 1 个盘子从 A 移到 B（子问题，递归）
     *      再将最大的盘子从 A 移到 C；
     *      再将 B 上 n - 1 个盘子从 B 移到 C（子问题，递归）
     *
     * 感受：
     *    当1个时候，直接移到C
     *    当2个时候，[2，1] 1先到b，然后2到c，然后1到c    c为工具柱子
     *    当3个时候，[3,2,1]
     *      1先到c，然后2到b，然后1到b   【上面 n - 1 个盘子从 A 移到 B（子问题，递归）】 这里c为工具盘
     *      然后3到c，                 【再将最大的盘子从 A 移到 C】
     *      然后1到a，然后2到c，然后1到c 【再将 B 上 n - 1 个盘子从 B 移到 C（子问题，递归）】  这里a为工具盘
     *
     * 参考视频：
     * 木子喵neko：https://www.bilibili.com/video/BV1SP4y137E9
     * 正月点灯笼：https://www.bilibili.com/video/BV1dx411S7sY
     * 会秃头的法学僧：https://www.bilibili.com/video/BV13U4y1Y77w
     */
    public void hanota(List<Integer> aList, List<Integer> bList, List<Integer> cList) {
        int n = aList.size();
        move(n, aList, bList, cList);
    }

    /**
     * 移到圆盘从a到c
     * @param n 移到n个圆盘
     * @param aList 起始
     * @param bList 工具
     * @param cList 目标
     */
    public void move(int n, List<Integer> aList, List<Integer> bList, List<Integer> cList) {
        if (n == 1) {
            cList.add(aList.remove(0));
        }
        // c为工具盘
        move(n - 1, aList, cList, bList);
        // 将最大的盘子从a到c
        cList.add(aList.get(0));
        // a为工具盘
        move(n - 1, bList, aList, cList);
    }

}
//leetcode submit region end(Prohibit modification and deletion)
