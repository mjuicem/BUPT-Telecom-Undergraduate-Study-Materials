OK，以下是一份详细的通信原理第6章学习笔记，涵盖了您提到的所有知识点，并加入了中英文对照和解释：

# 通信原理 第6章 学习笔记

## 6.1 引言

### 调制 (Modulation)

*   **定义:** 用基带信号m(t)去控制载波的某个参量，使其随m(t)变化。
*   **调制信号 m(t):**
    *   模拟调制 (Analog Modulation): m(t)是模拟基带信号，如音频信号。
    *   数字调制 (Digital Modulation): m(t)是数字基带信号，如PAM信号。
*   **载波 c(t) (Carrier):** 承载m(t)的信号。
    *   正弦调制 (Sinusoidal Modulation): 正弦型信号作为载波。
    *   脉冲调制 (Pulse Modulation): 周期性脉冲序列作为载波。

### 调制分类

*   **模拟正弦调制:** DSB-SC, AM, SSB, FM, PM, ...
*   **数字正弦调制:** OOK, 2FSK, BPSK, 2DPSK, QPSK, OQPSK, DQPSK, MASK, MPSK, MQAM, MFSK, MSK, GMSK, ...
*   **模拟脉冲调制:** PAM, PDM, PPM, ...
*   **数字脉冲调制:** PAM, PDM, PPM, ...

> 注: PCM, DPCM, ADPCM, DM等可以归在脉冲调制中，也可以归类在信源编码中的模拟信号数字化中。

### 数字正弦调制的进一步分类

*   **按调制参量:**
    *   幅度调制 (Amplitude Modulation): OOK, BPSK, QPSK, MASK, MQAM
    *   相位调制 (Phase Modulation): BPSK, QPSK, MPSK
    *   频率调制 (Frequency Modulation): 2FSK, MSK, GMSK, MFSK
*   **按进制数:**
    *   二进制调制 (Binary Modulation): OOK, BPSK, 2FSK, 2DPSK
    *   四进制调制 (Quaternary Modulation): QPSK, 4ASK, 4FSK
    *   高阶调制 (Higher-order Modulation): MPSK, MQAM, MFSK (通常QPSK不归在高阶调制)
*   **按前后符号间是否有依赖关系:**
    *   有记忆调制 (Modulation with Memory): 2DPSK, 2CPFSK, GMSK
    *   无记忆调制 (Memoryless Modulation): 其他
    
    > 注: 一切有记忆调制可以视同: 编码 + 无记忆调制
*   **按调制器是否为线性系统:**
    *   线性调制 (Linear Modulation): 调制器是线性时变系统，已调信号频谱与基带频谱是简单搬移关系。
    *   非线性调制 (Non-linear Modulation)
*   **按信号空间的维数:** 1D调制, 2D调制, 高维调制
*   **按是否支持非相干解调:** 相干调制, 非相干调制
*   **按包络是否恒定:** 恒包络调制, 非恒包络调制
*   **按带宽是否受限:**
    *   带宽受限 (Bandwidth Limited): 升余弦滚降系统, 部分响应系统, GMSK
    *   带宽不受限 (Bandwidth Unlimited): 基带采用矩形脉冲成形, MFSK

### 主要内容

*   **二进制调制:** OOK, 2FSK, BPSK, 2DPSK
*   **QPSK:** QPSK, OQPSK
*   **M进制调制:**
    *   信号空间 (Signal Space), 最佳接收 (Optimal Reception)
    *   MASK, MPSK, MQAM, MFSK

## 知识点总结（Summary of Knowledge Points）

### 一、二进制调制

|                        | OOK (On-Off Keying)                                          | 2FSK (Binary Frequency Shift Keying)                         | BPSK (Binary Phase Shift Keying)                             | 2DPSK (Differential Binary Phase Shift Keying)              |
| :--------------------- | :----------------------------------------------------------- | :----------------------------------------------------------- | :----------------------------------------------------------- | :---------------------------------------------------------- |
| 表示二进制信息的方法   | 载波通断 (有/无)                                             | 载波的频率变化                                               | 载波的正反极性                                               | 载波前后相位差                                              |
| 单个比特的信号表达式   | s1(t) = g<sub>T</sub>(t)⋅Acos(2πf<sub>c</sub>t), s2(t) = 0   | s1(t) = Acos(2πf<sub>1</sub>t), s2(t) = Acos(2πf<sub>2</sub>t) | s1(t) = g<sub>T</sub>(t)⋅Acos(2πf<sub>c</sub>t), s2(t) = -g<sub>T</sub>(t)⋅Acos(2πf<sub>c</sub>t) | 差分码的BPSK                                                |
| 带宽受限时             | 采用升余弦滚降, g<sub>T</sub>(t) 的频谱是根升余弦 (RRC)      | 采用MSK、GMSK等 (本课未讲, 默认基带脉冲g<sub>T</sub>(t)是矩形脉冲) | 采用升余弦滚降, g<sub>T</sub>(t)的频谱是根升余弦(RRC)        | 采用升余弦滚降, g<sub>T</sub>(t)的频谱是根升余弦(RRC)       |
| 比特序列的信号表达式   | A[∑<sub>n</sub> a<sub>n</sub>g<sub>T</sub>(t - nT<sub>b</sub>)]cos(2πf<sub>c</sub>t), a<sub>n</sub>∈{0,1} | b(t)cos(2πf<sub>1</sub>t) + b̅(t)cos(2πf<sub>2</sub>t) (2FSK是两个数据反相、载频不同的OOK的叠加) | A[∑<sub>n</sub> a<sub>n</sub>g<sub>T</sub>(t - nT<sub>b</sub>)]cos(2πf<sub>c</sub>t), a<sub>n</sub>∈{±1} |                                                             |
| 带宽                   | 基带为矩形: 2/T<sub>b</sub>; 基带为RRC: (1+α)/T<sub>b</sub>  | 2/T<sub>b</sub> + \|f<sub>1</sub> - f<sub>2</sub>\|          | 基带为矩形: 2/T<sub>b</sub>; 基带为RRC: (1+α)/T<sub>b</sub>  | 基带为矩形: 2/T<sub>b</sub>; 基带为RRC: (1+α)/T<sub>b</sub> |
| 最佳相干接收的误比特率 | (1/2)erfc(√(E<sub>b</sub>/2N<sub>0</sub>))                   | (1/2)erfc(√(E<sub>b</sub>/2N<sub>0</sub>))                   | (1/2)erfc(√(E<sub>b</sub>/N<sub>0</sub>))                    | 近似是BPSK的BER的2倍                                        |

### 二、QPSK

|                        | QPSK                                                         | OQPSK                                                        |
| :--------------------- | :----------------------------------------------------------- | :----------------------------------------------------------- |
| 特征                   | 用四种相位表示四进制符号 (表示2各比特); 是I/Q两路BPSK的叠加  | QPSK的Q路延迟T<sub>b</sub>时间, 以降低包络起伏               |
| 带宽                   | 基带为矩形: 1/T<sub>b</sub>; 基带为RRC: (1+α)/2T<sub>b</sub> | 与QPSK相同                                                   |
| 最佳相干接收的误比特率 | (1/2)erfc(√(E<sub>b</sub>/N<sub>0</sub>))                    | 与QPSK相同                                                   |
| 系统框图               | 见PDF中详细图示，包含映射, 脉冲成形, 载波调制, 带通信道, 高斯白噪声, 匹配滤波, 判决, 串并变换 | 见PDF中详细图示，与QPSK类似，但Q路有T<sub>b</sub>时间的延迟，可以和脉冲成形交换顺序。 |

### 三、M进制调制

|          | 概念                                                         |
| :------- | :----------------------------------------------------------- |
| 信号空间 | 波形是信号空间中的一个点, 每个点到原点的距离平方是能量。     |
| 最佳判决 | - MAP准则 (Maximum a posteriori probability): 判决为后验概率最大者<br>- ML准则 (Maximum Likelihood): 判决为似然概率最大者<br>- 最小欧氏距离准则: 判决为欧氏距离最小者<br>- 先验等概时, ML准则=MAP准则; AWGN信道时, ML=最小欧氏距离<br>- M个波形是空间中的M个点 (星座图)<br>- 根据星座图计算平均符号能量、最小欧氏距离<br>- 发送端将比特映射到星座点, 每个星座点对应一个波形。<br>- 收端将接收信号投影到信号空间, 按欧氏距离远近划分判决域 (默认先验等概, AWGN信道)<br>- 根据星座图画ML判决域;<br>- 格雷映射可以降低误比特率 |
| 带宽     | - MASK, MPSK, MQAM: 基带为矩形脉冲时，带宽为 R<sub>s</sub> = R<sub>b</sub> / log<sub>2</sub>M; 基带为RRC时，带宽为 (1+α)R<sub>s</sub> = (1+α)R<sub>b</sub> / log<sub>2</sub>M<br>- 正交MFSK, 频差为最小频差1/(2T<sub>s</sub>)时，带宽为 (M-1)/2T<sub>s</sub> + 2/T<sub>s</sub> = (M+3)/(2T<sub>s</sub>) |

### 系统框图 (MASK, MPSK, MQAM, 矩形星座MQAM)

*   详细的系统框图见PDF。
*   包含: 比特流, 串并变换, 星座映射, 脉冲成形, 载波调制 (cos/sin), 信道, 高斯白噪声, 匹配滤波, 判决, 并串变换等模块。

### 星座图 (Constellation)

*   **MASK:** 星座图可以任意, 标准MASK的星座图对称均匀。OOK和BPSK是MASK在M=2时的特例。正常MASK的相位是均匀的。
*   **MPSK:** 星座图为圆周上等间隔的点。
*   **MQAM:** 星座图可以任意, 常规MQAM星座图为矩形。MASK, MPSK是一般MQAM的特例。QPSK是矩形星座的4QAM。
*   **MFSK:** 给定E<sub>s</sub>时, 星座点之间的距离恒为√(2E<sub>s</sub>)。以原点为中心, 则所有星座点都位于半径为√E<sub>s</sub>的高维球面上。以任意一个星座点为中心, 则其他M-1各星座点都位于半径为√(2E<sub>s</sub>)的高维球面上。M增大时, 相邻的星座点数增加, 星座点之间的距离不变。给定E<sub>b</sub>的条件下, 星座点之间的距离随M的增加而增加。

### 误码率

| 调制方式      | SER (Symbol Error Rate)                                      | BER (Bit Error Rate)                                  |
| ------------- | :----------------------------------------------------------- | :---------------------------------------------------- |
| 2ASK (OOK)    | (1/2)erfc(√(E<sub>b</sub>/2N<sub>0</sub>))                   | (1/2)erfc(√(E<sub>b</sub>/2N<sub>0</sub>))            |
| 2ASK (2PSK)   | (1/2)erfc(√(E<sub>b</sub>/N<sub>0</sub>))                    | (1/2)erfc(√(E<sub>b</sub>/N<sub>0</sub>))             |
| 标准MASK, M≥4 | ( (M-1)/M ) * (2erfc(√((6/(M<sup>2</sup>-1))(E<sub>s</sub>/N<sub>0</sub>)))) = ( (M-1)/M ) * (2erfc(√((6log<sub>2</sub>M/(M<sup>2</sup>-1))(E<sub>b</sub>/N<sub>0</sub>))) ) | 格雷映射高信噪比下 BER ≈ SER/log<sub>2</sub>M         |
| 矩形星座MQAM  | 2(1-1/√M)P<sub>√M</sub>，其中P<sub>√M</sub>是√M进制ASK的SER  | 格雷映射高信噪比下 BER ≈ SER/log<sub>2</sub>M         |
| 一般M进制调制 | SER ≈ (n/2)erfc(√(d<sub>min</sub><sup>2</sup>/4N<sub>0</sub>)) 其中d<sub>min</sub>是星座图上的最小距离, n是相邻星座点的个数。 | 若能格雷映射, 则高信噪比下 BER ≈ SER/log<sub>2</sub>M |
| 正交MFSK      |                                                              | BER = (M/(2(M-1))) * SER                              |
## 详细知识点

### 6.6 OOK (On-Off Keying)

*   **原理:** 以载波的通 (有) 断 (无) 来表达二进制信息。
*   **波形:**  OOK信号可以看作是一个正弦波，其幅度在A, 0之间切换，因此也可称为二进制移幅键控 (2ASK)。对载波做on、off的操作等同于对其乘1、0。可以看作是单极性NRZ与载波相乘。
*   **产生:**
    *   开关键控
    *   DSB调制:  其中a<sub>n</sub>取值为1或0，b(t)是单极性NRZ，基带成形脉冲g<sub>T</sub>(t)是宽度为T<sub>b</sub>的矩形脉冲。
*   **表达式:**
    *   在[0, T<sub>b</sub>]时间内, OOK发送两种波形 s<sub>1</sub>(t) = A⋅cos(2πf<sub>c</sub>t) 和 s<sub>2</sub>(t) = 0 之一, 分别表示二进制数据的1或0。s<sub>1</sub>(t) 和 s<sub>2</sub>(t) 谁表示1谁表示0可以自由规定。
    *   在无限时间−∞ < t < ∞内, OOK信号表达式为 s<sub>OOK</sub>(t) = b(t)⋅Acos(2πf<sub>c</sub>t) = A[∑<sub>n</sub> a<sub>n</sub>g<sub>T</sub>(t - nT<sub>b</sub>)]cos(2πf<sub>c</sub>t), a<sub>n</sub>∈{0,1}。它是以A⋅b(t)为复包络的DSB信号。
*   **单极性NRZ与双极性NRZ的关系:** 单极性NRZ是双极性NRZ叠加直流。利用此关系可以推导出OOK信号的另一种表达式: s<sub>OOK</sub>(t) = (A/2)[∑<sub>n</sub> ã<sub>n</sub>g<sub>T</sub>(t - nT<sub>b</sub>) + 1]cos(ω<sub>c</sub>t) = (A/2)[b̃(t) + 1]cos(ω<sub>c</sub>t), 其中b̃(t)是幅度为±1的双极性NRZ。上式对b̃(t)来说是一个调幅系数为1的AM信号。
*   **功率谱密度:** OOK信号s(t) = A⋅b(t)cos(ω<sub>c</sub>t)的功率谱密度是其复包络A⋅b(t)的功率谱密度的搬移。
    *   单极性NRZ信号b(t)是双极性NRZ叠加直流。
    *   推导出b(t)和s(t)的功率谱密度公式。
*   **带宽:** OOK的主瓣带宽是2R<sub>b</sub>, 按主瓣带宽计算的频带利用率是0.5bit/s/Hz。
*   **接收:**
    *   **匹配滤波器接收:**  在[0, T<sub>b</sub>]时间内, OOK发送s<sub>1</sub>(t) = A⋅cos(2πf<sub>c</sub>t)或s<sub>2</sub>(t) = 0⋅s<sub>1</sub>(t), 这是一种以g(t) = {A⋅cos(2πf<sub>c</sub>t) (0 ≤ t ≤ T<sub>b</sub>), 0 (else)}为脉冲的单极性PAM, 可用匹配滤波器接收。
        *   接收信号: r(t) = s<sub>i</sub>(t) + n<sub>w</sub>(t)
        *   匹配滤波器对s<sub>1</sub>(t)匹配: h(t) = s<sub>1</sub>(T<sub>b</sub> - t)
        *   采样判决, 计算判决量, 推导出误比特率公式。
    *   **匹配滤波器输出波形分析:** 通过卷积运算分析匹配滤波器输出波形。
    *   **相关解调器接收:** 匹配滤波器+采样=相关器。
    *   **相干解调+基带匹配滤波器接收:** OOK是单极性NRZ对载波做DSB调制, 故也可以先做DSB解调, 然后对单极性NRZ信号进行匹配滤波器接收。
    *   **相干解调+基带相关器接收:** 在基带, 匹配滤波器+采样也等价于相关器。
    *   **非相干解调:** OOK是一种AM信号, 也可以用包络检波器进行非相干解调。其中带通滤波器可设计为对复包络匹配的匹配滤波器, 以最大限度地抑制噪声。相干解调需要建立同步载波。非相干解调无此需要, 故实现复杂度低, 但性能有损失。
*   **频带受限:**  如果带宽受限, 需要将基带信号中的矩形成形脉冲改成根升余弦频谱脉冲。OOK信号表达式仍然是s(t) = A⋅b(t)cos(ω<sub>c</sub>t), 只是其中的b(t)从单极性NRZ变成了根升余弦的单极性PAM信号。接收端的主流做法是基带匹配。误比特率公式仍然是 P<sub>b</sub> = (1/2)erfc(√(E<sub>b</sub>/2N<sub>0</sub>))。

### 6.6 2PSK (Binary Phase Shift Keying)

*   **定义:** BPSK也叫2PSK, 是用二进制数字基带信号控制正弦载波的相位。
*   **产生:**
    *   模拟调制法: 使用双极性2PAM信号进行调制。
    *   键控载波法: 通过开关控制载波相位 (0或π)。
*   **表达式:**
    *   在(-∞, ∞)时间内 (无穷个比特): s<sub>BPSK</sub>(t) = b(t)⋅Acos(2πf<sub>c</sub>t) = A[∑<sub>n=-∞</sub><sup>∞</sup> a<sub>n</sub>g<sub>T</sub>(t - nT<sub>b</sub>)]cos(2πf<sub>c</sub>t)
    *   在(0, T<sub>b</sub>)时间内 (单个比特): s<sub>BPSK</sub>(t) = {s<sub>1</sub>(t) = Acos(2πf<sub>c</sub>t) (数据1), s<sub>2</sub>(t) = Acos(2πf<sub>c</sub>t + π) = -Acos(2πf<sub>c</sub>t) (数据0)}
*   **波形:** BPSK用载波是否反相表达二进制信息0、1。
*   **功率谱密度:**  s<sub>BPSK</sub>(t) = b(t)⋅Acos(2πf<sub>c</sub>t)是DSB信号, 其功率谱密度为 P<sub>s</sub>(f) = (A<sup>2</sup>/4)[P<sub>b</sub>(f - f<sub>c</sub>) + P<sub>b</sub>(f + f<sub>c</sub>)]。
    *   b(t) = ∑<sub>n=-∞</sub><sup>∞</sup> a<sub>n</sub>g<sub>T</sub>(t - nT<sub>b</sub>)是双极性NRZ码, 其中a<sub>n</sub>∈{±1}。
    *   推导出g<sub>T</sub>(t)和b(t)的功率谱密度公式。
*   **带宽:** 基带信号的主瓣带宽是W = 1/T<sub>b</sub>, 主瓣带宽是B = 2/T<sub>b</sub>。按主瓣计算的频带利用率是R<sub>b</sub>/B = 1/2 bit/s/Hz。功率谱密度中无离散载频分量。
*   **接收:**
    *   匹配滤波器接收:  BPSK信号是一个双极性信号, 可以用匹配滤波器来接收。假设f<sub>c</sub>是R<sub>b</sub> = 1/T<sub>b</sub>的整倍数, 匹配滤波器h(t)对s<sub>1</sub>(t)匹配: h(t) = s<sub>1</sub>(T<sub>b</sub> - t) = s<sub>1</sub>(t)。
    *   推导出判决器的输入, 误码率等公式。
    *   匹配滤波器+采样=相关器, 2PSK接收的一个等价形式是相关器接收。
    *   在积分区间内s<sub>1</sub>(t) = Acos(ω<sub>c</sub>t), 因此相关器接收也等价于相干解调器 (或称同步解调器)。
    *   相干解调+基带匹配滤波器接收: BPSK是双极性NRZ对载波做DSB调制, 故也可以先做DSB解调, 然后对单极性NRZ信号进行匹配滤波器接收。
    *   相干解调+基带相关器接收: 在基带, 匹配滤波器+采样也等价于相关器。
    *   以上三种接收机完全等价, 它们都属于相干解调: 都要求准确已知s<sub>1</sub>(t)的相位。
*   **误比特率公式:** P<sub>b</sub> = (1/2)erfc(√(E<sub>b</sub>/N<sub>0</sub>))。这是一切双极性PAM的误比特率公式。双极性PAM的特征是用波形的正负极性来表示数据。双极性NRZ、BPSK都是双极性PAM。
*   **限带传输:** 如果信道带宽有限, 要求发送信号的带宽严格限制在一定范围内, 可将发送信号中的基带脉冲从矩形换成频谱是根号升余弦的脉冲。
    *   推导出功率谱密度, 带宽, 频带利用率等公式。
    *   限带情况下的BPSK系统框图。
*   **小结:**
    *   BPSK用载波的相位表示二进制信息
    *   实现方式: 双极性NRZ做DSB调制或者开关键控
    *   频谱: 主瓣带宽是比特率的2倍, 按主瓣计算的频带利用率是0.5bit/s/Hz。频谱无载频线谱分量
    *   接收: 有多种等价方式, 包括匹配滤波器、相关器等。BPSK只能相干解调, 不能非相干解调
    *   误比特率公式: P<sub>b</sub> = (1/2)erfc(√(E<sub>b</sub>/N<sub>0</sub>))
    *   限带传输: 带宽受限时基带脉冲应采用根升余弦滚降脉冲。此时误比特率公式不变, 绝对带宽是(1 + α)R<sub>b</sub>, 频带利用率是1/(1 + α)

### 6.7 2DPSK (Differential Binary Phase Shift Keying)

*   **问题:**
    *   BPSK的频带利用率及抗噪声性能都是最好的, 但存在的问题是:
        *   不支持非相干解调, 只能相干解调
        *   相干解调要求接收端具有与发端同频同相的同步载波。载波同步有盲和非盲两类。虽然目前主流 (如3、4、5G系统) 是用非盲方式, 但盲载波估计也有广泛应用。盲估计得到的载波存在相位模糊问题。
*   **解决:** 针对BPSK所存在的不支持非相干解调、相干解调在盲载波同步下有相位模糊这两个问题, 提出了2DPSK。
*   **原理:** 2DPSK是将数据先做差分编码, 然后进行BPSK调制。
    *   差分编码器: b<sub>n</sub>和d<sub>n-1</sub>进行模2加得到d<sub>n</sub>。
    *   BPSK调制器
*   **定义:** 称原始数据b<sub>n</sub>∈{0,1}为绝对码, 差分编码后的d<sub>n</sub> = b<sub>n</sub>⊕d<sub>n-1</sub>为相对码
*   **表达式:** DPSK信号为 s<sub>DPSK</sub>(t) = b(t)⋅Acos(ω<sub>c</sub>t) = A[∑<sub>n</sub> a<sub>n</sub>g<sub>T</sub>(t - nT<sub>b</sub>)]cos(ω<sub>c</sub>t), 其中a<sub>n</sub>∈{-1, +1}。若b(t)是幅度为1的双极性NRZ, 则2DPSK信号为 s<sub>DPSK</sub>(t) = Acos(ω<sub>c</sub>t + θ<sub>n</sub>) = Acos(ω<sub>c</sub>t + π/2(1 - a<sub>n</sub>)), 其幅度始终是A, 相位θ<sub>n</sub>∈{0, π}。
*   **特点:** 在DPSK中, 原始数据携带在前后相位差中。
*   **波形:**
    *   在BPSK中, 数据为1时发送信号的相位与载波比是0相, 数据为0时为反相。每个比特周期内的相位与前一比特周期内的相位无关
    *   在DPSK中, 数据为1时发送信号的相位与前一时刻比是反相, 数据为0时相位保持与前一时刻相同
*   **频谱:** DPSK信号对{d<sub>n</sub>}来说是BPSK信号。假设原始数据{b<sub>n</sub>}独立等概, 则差分编码后的{d<sub>n</sub>}也是独立等概序列。因此, DPSK的功率谱密度与BPSK完全一样。
    *   若基带采用矩形脉冲成形, b(t)是双极性NRZ, DPSK的主瓣带宽是数据速率的2倍: B = 2/T<sub>b</sub> = 2R<sub>b</sub>, 按主瓣计算的频带利用率是0.5bit/s/Hz。
    *   若基带采用根号升余弦频谱脉冲, b(t)是双极性PAM, DPSK的带宽是B = (1+α)/T<sub>b</sub> = (1+α)R<sub>b</sub>, 频带利用率是1/(1+α) bit/s/Hz, 极限频带利用率是1bit/s/Hz。
*   **解调:**
    *   **相干解调:**
        *   DPSK的发送端: 数据先差分编码, 然后做BPSK。
        *   DPSK的接收端可以有两种选项: 相干解调、非相干解调
        *   DPSK的相干解调指: 先BPSK相干解调, 然后差分译码。
        *   有噪声的情况下, BPSK的解调输出可能有差错, 导致差分译码的结果也会出错。
        *   推导出误码率公式。
    *   **非相干解调:**
        *   在DPSK中, 原始数据携带在前后相位差中, 因此可以用前一比特周期内的接收信号作为载波。如果本比特周期与前一比特周期相位相同, 则 (无噪声时) 采样值为正, 反之为负。此法称为差分相干解调, 它不要求接收端恢复同步载波, 故属于非相干解调。
        *   名称有相干字样是因为它形似相干解调。上图属于带通差分, 它要求f<sub>c</sub>是R<sub>b</sub> = 1/T<sub>b</sub>的整倍数。还有一种版本是基带差分, 不要求f<sub>c</sub>是R<sub>b</sub>的整倍数, 但需要用I/Q两路解调。DPSK非相干解调还有其他版本。
        *   在DPSK的差分解调将本比特周期的信号与前一比特周期的信号比较相位, 从而得出判决解决。由于乘法器的两个输入都有噪声, 导致非相干解调的性能略差。若带通滤波器对复包络匹配 (此时滤波器的设计无需知道发送信号的载波相位), 可以证明最佳非相干解调的误比特率为P<sub>非相干</sub> = (1/2)exp(-E<sub>b</sub>/N<sub>0</sub>)。对于P<sub>b</sub> = 10<sup>-4</sup>, 非相干解调需要的E<sub>b</sub>/N<sub>0</sub>约为9.3dB, 与理想BPSK相比, 差分解调的性能损失约为1.1dB。

### 6.8 QPSK (Quadrature Phase Shift Keying)

*   **定义:** QPSK也叫4PSK, 4PSK的意思是四相移相键控, 表明正弦载波有四个可能的相位。QPSK是Quadrature Phase Shift Keying的缩写, 表明它是I/Q正交 (quadrature) 的两个PSK。
*   **波形:**  4PSK是一种四进制信号, 它在[0, T<sub>s</sub>]时间内发送以下四种信号之一: s<sub>i</sub>(t) = Acos(ω<sub>c</sub>t + θ<sub>i</sub>), i = 1, 2, 3, 4, 0 ≤ t ≤ T<sub>s</sub>。
    *   理论上, 只要θ<sub>1</sub>, θ<sub>2</sub>, θ<sub>3</sub>, θ<sub>4</sub>是四种不同的相位都可以叫4PSK。实际设计中一般将θ<sub>1</sub>, θ<sub>2</sub>, θ<sub>3</sub>, θ<sub>4</sub>设计为间隔π/2的均匀相位。
    *   波形图和示例见PDF。
*   **产生:**
    *   **键控法:** 通过开关控制载波相位。
    *   **调相法:** 用四电平信号进行相位调制。
    *   **两路正交的BPSK调制:**  实际中一般是用两个I/Q正交的BPSK来产生QPSK。s(t) = I(t)⋅(A/√2)cos(2πf<sub>c</sub>t) - Q(t)⋅(A/√2)sin(2πf<sub>c</sub>t) = Acos(2πf<sub>c</sub>t + θ), I(t), Q(t)是取值于±1的双极性NRZ。s(t)的复包络是(A/√2)[I(t) + j⋅Q(t)], 包络是(A/√2)√(I<sup>2</sup>(t) + Q<sup>2</sup>(t)) = A, s(t)的相位θ = tan<sup>-1</sup>(Q(t)/I(t)) ∈ {±π/4, ±3π/4}。
*   **比特映射:** 4PSK是四进制信号, 每个符号携带两个比特。两个比特对应到四种波形 (四个相位) 时, 有4! = 24种方式。
    *   **格雷映射 (Gray Mapping):** 在多进制调制中, 比特到符号的映射是有讲究的。一种有代表性的映射规则是符合格雷码 (Gray code) 顺序, 称为格雷映射。两个比特的自然码顺序是00、01、10、11, 格雷码顺序是00、01、11、10。其特点是: 顺序相邻者 (包括首尾) 只有1比特不同。如果给定误符号率, 如果误符号率比较小, 那么符号出错基本会错成相邻的, 此时若采用格雷映射, 可以减少比特出错。即格雷映射在高信噪比下对误比特率有利。
*   **功率谱密度:** QPSK信号是I/Q两路独立的2PSK信号叠加。推导出功率谱密度公式。
*   **带宽:** QPSK降低符号速率, 所需带宽缩小了, 主瓣宽度是2PSK的一半。
*   **接收机:** QPSK是互不干扰、携带不同数据的两个BPSK。QPSK的接收机也是两个单独的BPSK接收机, 最后再将两个BPSK接收机的判决结果并串转换为一路输出。I/Q两路的两个BPSK接收机可以是带通匹配、带通相关, 也可以是基带匹配、基带相关。
*   **误比特率:**  推导出误比特率公式。

### 6.9 OQPSK (Offset Quadrature Phase Shift Keying)

*   **问题:**
    *   基带采用矩形脉冲的QPSK的恒定包络, 但功率谱密度是sinc<sup>2</sup>形状, 旁瓣较大
    *   采用升余弦滚降的QPSK的频谱能满足限带要求, 但包络起伏过大, 只能采用功率效率低、价格高的线性功放
*   **解决:** 偏移四相移相键控OQPSK。将I路和Q路信号在时间上错开T<sub>b</sub> = T<sub>s</sub>/2时间, 使I路和Q路的零点错开, 包络变成A(t) = √(a<sub>I</sub><sup>2</sup>(t) + a<sub>Q</sub><sup>2</sup>(t - T<sub>b</sub>))。
*   **相位变化关系:** 见PDF中OQPSK中的串并变换及基带信号波形图。
*   **系统框图:** 见PDF中OQPSK系统框图。Q路延迟T<sub>b</sub>。
*   **与QPSK的比较:**
    *   OQPSK的功率谱密度: 与QPSK相同
    *   OQPSK的误比特率: 与QPSK相同
    *   OQPSK是QPSK的改进, 在限带场景下能减小信号包络的起伏, 从而可以使用功率效率高、价格便宜的非线性功率放大器

### 6.12 M进制调制的最佳接收

*   **问题:**
    *   发送M进制数字调制信号波形s<sub>1</sub>(t), s<sub>2</sub>(t), ..., s<sub>M</sub>(t)中的某一个
    *   发送的信号受到了加性高斯白噪声 (AWGN) 干扰, 接收端收到r(t)
    *   接收端需要根据收到的r(t), 最佳地猜测 (判决) 发送端发送的究竟是s<sub>1</sub>(t), s<sub>2</sub>(t), ..., s<sub>M</sub>(t)中的哪一个?
    *   在通信中, 最佳的含义是猜错的概率最小。也就是: 收到r(t)的条件下, 猜s<sub>1</sub>(t), s<sub>2</sub>(t), ..., s<sub>M</sub>(t)中最有可能的那个
    
    好的，让我们继续完善这份学习笔记，深入探讨后续的知识点。
    
    *   **接收端已知条件：**
        *   已知星座图 {s<sub>1</sub>, s<sub>2</sub>, ..., s<sub>M</sub>}
        *   已知先验概率 P(s<sub>1</sub>), P(s<sub>2</sub>), ..., P(s<sub>M</sub>)
        *   已知信道转移概率 P(r\|s<sub>1</sub>), P(r\|s<sub>2</sub>), ..., P(r\|s<sub>M</sub>)
    
        > 注：信道转移概率也叫似然概率。如果接收信号r的元素是连续随机变量（本章中就是这个情况），可将概率改成概率密度，此时称p(r\|s<sub>1</sub>), p(r\|s<sub>2</sub>), ..., p(r\|s<sub>M</sub>)为似然函数。
    
    *   **似然函数示例:**
        *   **一维:** 对于一维调制, 若发送星座点为s<sub>i</sub>的信号s<sub>i</sub>(t) = s<sub>i</sub>f<sub>1</sub>(t), 则接收信号是r(t) = s<sub>i</sub>f<sub>1</sub>(t) + n<sub>w</sub>(t)。投影到信号空间后是r = s<sub>i</sub> + n。其中n是高斯白噪声的投影, 是均值为零, 方差为N<sub>0</sub>/2的高斯随机变量。
        *   **二维:** 对于二维调制, 若发送星座点为s<sub>i</sub> = (s<sub>i1</sub>, s<sub>i2</sub>)的信号s<sub>i</sub>(t) = s<sub>i1</sub>f<sub>1</sub>(t) + s<sub>i2</sub>f<sub>2</sub>(t), 则接收信号是r(t) = s<sub>i</sub>(t) + n<sub>w</sub>(t)。投影到信号空间后得到r(t)在该空间中的坐标向量为r = (r<sub>1</sub>, r<sub>2</sub>), 其中r<sub>1</sub> = s<sub>i1</sub> + n<sub>1</sub>, r<sub>2</sub> = s<sub>i2</sub> + n<sub>2</sub>。其中n<sub>1</sub>, n<sub>2</sub>是高斯白噪声的投影, 它们是独立同分布的零均值高斯随机变量, 方差均为N<sub>0</sub>/2。
    
    *   **判决域:**
        *   r是N维空间的一个点, 对任意输入的向量r, 判决器必须回答 (判决) 发送的是s<sub>1</sub>, s<sub>2</sub>, ..., s<sub>M</sub>中的哪一个。判决这个操作是确定性的: 相同的输入一定产生相同的输出。
        *   判决器是一个函数映射, 它将ℝ<sup>N</sup>中的点映射到集合{s<sub>1</sub>, s<sub>2</sub>, ..., s<sub>M</sub>}。反过来看, 集合{s<sub>1</sub>, s<sub>2</sub>, ..., s<sub>M</sub>}中的每个点对应ℝ<sup>N</sup>中的一个子集, 这样的子集叫判决域。
        *   判决器的工作是: 如果接收向量r落在星座点s<sub>i</sub>的判决域D<sub>i</sub>内, 则判定发送的是s<sub>i</sub>。
        *   设计接收机的问题变成: 如何将空间ℝ<sup>N</sup>分成M份, 才能使判决错误率最小?
    
    *   **MAP (Maximum a posteriori) 判决域:** 判决域的划分满足, 若r落入判决域D<sub>i</sub>, 则后验概率Pr{s<sub>i</sub>\|r}一定是最大的, 即Pr{s<sub>i</sub>\|r} ≥ Pr{s<sub>k</sub>\|r}, ∀k ≠ i。
    *   **ML (Maximum Likelihood) 判决域:** 判决域的划分满足, 若r落入判决域D<sub>i</sub>, 则似然概率Pr{r\|s<sub>i</sub>}一定是最大的, 即Pr{r\|s<sub>i</sub>} ≥ Pr{r\|s<sub>k</sub>}, ∀k ≠ i。对于连续随机变量, 可将概率Pr{r\|s<sub>i</sub>}换成概率密度p(r\|s<sub>i</sub>)。
    
    *   **贝叶斯公式:** 后验概率Pr{s<sub>i</sub>\|r}、似然概率Pr{r\|s<sub>i</sub>}、先验概率Pr{s<sub>i</sub>}三者之间的关系是: Pr{s<sub>i</sub>, r} = Pr{s<sub>i</sub>\|r}Pr{r} = Pr{r\|s<sub>i</sub>}Pr{s<sub>i</sub>} => Pr{s<sub>i</sub>\|r} = (Pr{r\|s<sub>i</sub>}Pr{s<sub>i</sub>})/Pr{r}
    
    *   **先验等概时, MAP = ML:** 如果Pr{s<sub>i</sub>} = 1/M与s<sub>i</sub>无关, 则Pr{s<sub>i</sub>\|r} = (Pr{r\|s<sub>i</sub>})/(M⋅Pr{r})。此时若Pr{s<sub>k</sub>\|r} ≥ Pr{s'<sub>k</sub>\|r}, 必有Pr{r\|s<sub>k</sub>} ≥ Pr{r\|s'<sub>k</sub>}, 反之亦然。因此, 在先验等概的情况下, 按MAP准则设计ML判决域就是MAP判决域。
    
        > 注: 给定信道条件就是给定了似然函数, 似然函数是已知条件, 大部分情况下都有简洁的表达式。而后验概率不是算法的已知条件, 大部分情况下, 后验概率的表达式比较复杂。所以, 问题从MAP演变到ML, 是题目得到了大大的简化。
    
    *   **AWGN信道下的最佳接收:**
        *   对于AWGN信道, 基于ML准则的判决规则等价于寻求在距离上最接近于接收信号矢量r的信号s<sub>i</sub>。
        *   **MAP准则 -> (先验等概) -> ML准则 -> (AWGN信道) -> 最小距离检测**
        *   **最佳接收过程:** r(t) -> 投影 r = [r<sub>1</sub>, r<sub>2</sub>, ..., r<sub>N</sub>] -> 检测器
        *   **实现:**
            *   相关解调器
            *   匹配滤波器
    
    ### 6.13 MASK (M-ary Amplitude Shift Keying)
    
    *   **原理:** MASK是MPAM基带信号对载波做DSB调制。
    *   **表达式:** s<sub>MASK</sub>(t) = b(t)⋅Acos(ω<sub>c</sub>t) = [∑<sub>n</sub> a<sub>n</sub>g<sub>T</sub>(t - nT<sub>s</sub>)]Acos(ω<sub>c</sub>t)
    *   **基带脉冲:** g<sub>T</sub>(t)典型是NRZ矩形 (带宽不受限) 或者g<sub>T</sub>(t)的频谱是根升余弦 (带宽受限)。
    *   **特例:**
        *   M=2所对应的2ASK。
        *   若a<sub>n</sub>∈{±1}, 则2ASK是BPSK。
        *   若a<sub>n</sub>∈{0, 1}, 则2ASK是OOK。
    *   **波形:** 见PDF中波形图。
    *   **功率谱密度:**
        *   MASK信号的功率谱密度是b(t)功率谱密度的搬移: P<sub>s</sub>(f) = (A<sup>2</sup>/4)[P<sub>b</sub>(f - f<sub>c</sub>) + P<sub>b</sub>(f + f<sub>c</sub>)]
        *   MASK信号的带宽是基带MAPM信号b(t)带宽的2倍
        *   MASK的频带利用率是基带MAPM频带利用率的1/2
        *   假设{a<sub>n</sub>}是零均值不相关序列且E[a<sub>n</sub><sup>2</sup>] = σ<sub>a</sub><sup>2</sup>, 则b(t)的功率谱密度是 P<sub>b</sub>(f) = (σ<sub>a</sub><sup>2</sup>/T<sub>s</sub>)|G<sub>T</sub>(f)|<sup>2</sup>
        *   根据不同的g<sub>T</sub>(t) (矩形脉冲、奈奎斯特脉冲、根升余弦脉冲) 推导出相应的带宽和频带利用率公式。
    *   **信号的矢量表示:**
        *   假设基带脉冲g<sub>T</sub>(t)是矩形。
        *   考虑单个符号。从基带来说, 系统在0 ≤ t ≤ T<sub>s</sub>内发送M种不同的基带波形b<sub>1</sub>(t) = a<sub>1</sub>g<sub>T</sub>(t), b<sub>2</sub>(t) = a<sub>2</sub>g<sub>T</sub>(t), ..., b<sub>M</sub>(t) = a<sub>M</sub>g<sub>T</sub>(t)之一。
        *   在标准MASK中, M种不同的幅度值a<sub>1</sub>, a<sub>2</sub>, ..., a<sub>M</sub>采取对称设计: a<sub>i</sub>∈{±1, ±3, ..., ±(M-1)}。a<sub>i</sub> = 2i - 1 - M
        *   基带波形经过DSB调制后形成MASK的M种不同的波形: s<sub>i</sub>(t) = b<sub>i</sub>(t)cos(ω<sub>c</sub>t) = a<sub>i</sub>g<sub>T</sub>(t)cos(ω<sub>c</sub>t), i = 1, ..., M
    *   **星座图:**
        *   归一化基函数: f<sub>1</sub>(t) = √(2/E<sub>g</sub>)g<sub>T</sub>(t)cos(ω<sub>c</sub>t), 其中E<sub>g</sub> = ∫<sub>0</sub><sup>T<sub>s</sub></sup> g<sub>T</sub><sup>2</sup>(t)dt
        *   信号投影: s<sub>i</sub> = ∫<sub>0</sub><sup>T<sub>s</sub></sup> s<sub>i</sub>(t)f<sub>1</sub>(t)dt = √(E<sub>g</sub>/2)a<sub>i</sub>
        *   矢量表示: s<sub>i</sub>(t) = s<sub>i</sub>f<sub>1</sub>(t) => s<sub>i</sub> = [s<sub>i</sub>] (i = 1, ..., M)
        *   欧氏距离: d<sub>mn</sub> = √(s<sub>m</sub> - s<sub>n</sub>)<sup>2</sup> = √(E<sub>g</sub>/2)|a<sub>m</sub> - a<sub>n</sub>| = √(2E<sub>g</sub>)|m - n|
        *   符号能量: 第i个信号波形能量: E<sub>i</sub> = |s<sub>i</sub>|<sup>2</sup> = (E<sub>g</sub>/2)a<sub>i</sub><sup>2</sup>
        *   平均符号能量: E<sub>s</sub> = (1/M)∑<sub>i=1</sub><sup>M</sup> E<sub>i</sub> = (E<sub>g</sub>/(2M))∑<sub>i=1</sub><sup>M</sup> (2i - 1 - M)<sup>2</sup> = (M<sup>2</sup> - 1)/6 E<sub>g</sub>
    *   **最佳接收:**
        *   MASK信号的最佳接收框图。
        *   求观察矢量r = [r<sub>1</sub>]。r<sub>1</sub> = ∫<sub>0</sub><sup>T</sup> r(t)f<sub>1</sub>(t)dt
        *   当发送等概时, ML = MAP, 判决准则为: ŝ = argmax<sub>s<sub>i</sub></sub> p(r<sub>1</sub>\|s<sub>i</sub>)
    *   **误符号率:**
        *   M=2时的误比特率
        *   M=4时的误符率
        *   推广至MASK, 误符率: P<sub>M</sub> = (2(M-1)/M)Q(√(d<sub>min</sub><sup>2</sup>/2N<sub>0</sub>)) = (2(M-1)/M)Q(√(2E<sub>g</sub>/N<sub>0</sub>))
        *   平均比特能量: E<sub>b</sub> = E<sub>s</sub>/log<sub>2</sub>M = ((M<sup>2</sup>-1)E<sub>g</sub>)/(6log<sub>2</sub>M)
        *   理论信噪比E<sub>b</sub>/N<sub>0</sub>一定时, M↑, P<sub>M</sub>↑
        *   格雷码映射下, 误比特率近似为: P<sub>b</sub> ≈ P<sub>M</sub>/log<sub>2</sub>M
    
    ### 6.14 MPSK (M-ary Phase Shift Keying)
    
    *   **原理:** MPSK的M种不同波形是对载波做PM调制形成的。s<sub>i</sub>(t) = g<sub>T</sub>(t)cos(ω<sub>c</sub>t + θ<sub>i</sub>), i = 1, 2, ..., M。简单起见, 以下假设g<sub>T</sub>(t)是幅度为A, 持续时间为[0, T<sub>s</sub>]的空矩形。
    *   **表达式:**
        *   s<sub>i</sub>(t) = A⋅cos(ω<sub>c</sub>t + θ<sub>i</sub>), 0 ≤ t ≤ T<sub>s</sub>
        *   MPSK展开后是I/Q两个有相关性的MPAM构成的正交调制: s<sub>i</sub>(t) = g<sub>T</sub>(t)cos(ω<sub>c</sub>t + θ<sub>i</sub>) = g<sub>T</sub>(t)cos(θ<sub>i</sub>)⋅cos(ω<sub>c</sub>t) - g<sub>T</sub>(t)sin(θ<sub>i</sub>)⋅sin(ω<sub>c</sub>t) = a<sub>ic</sub>⋅g<sub>T</sub>(t)⋅cos(ω<sub>c</sub>t) - a<sub>is</sub>⋅g<sub>T</sub>(t)⋅sin(ω<sub>c</sub>t), 其中a<sub>ic</sub> = cosθ<sub>i</sub>, a<sub>is</sub> = sinθ<sub>i</sub>
    *   **星座图:**
        *   不同波形只是相位不同, 它们有相同的能量。平均符号能量: E<sub>s</sub> = (A<sup>2</sup>T<sub>s</sub>)/2 = E<sub>g</sub>/2
        *   归一化基函数: f<sub>1</sub>(t) = √(2/E<sub>g</sub>)g<sub>T</sub>(t)cos(ω<sub>c</sub>t), f<sub>2</sub>(t) = -√(2/E<sub>g</sub>)g<sub>T</sub>(t)sin(ω<sub>c</sub>t)
        *   信号投影: s<sub>i1</sub> = ∫<sub>0</sub><sup>T<sub>s</sub></sup> s<sub>i</sub>(t)f<sub>1</sub>(t)dt = √E<sub>s</sub>a<sub>ic</sub>, s<sub>i2</sub> = ∫<sub>0</sub><sup>T<sub>s</sub></sup> s<sub>i</sub>(t)f<sub>2</sub>(t)dt = √E<sub>s</sub>a<sub>is</sub>
        *   矢量表示: s<sub>i</sub>(t) = s<sub>i1</sub>f<sub>1</sub>(t) + s<sub>i2</sub>f<sub>2</sub>(t) => s<sub>i</sub> = [s<sub>i1</sub>, s<sub>i2</sub>] = [√E<sub>s</sub>a<sub>ic</sub>, √E<sub>s</sub>a<sub>is</sub>]
        *   s<sub>i</sub>(t)与s<sub>j</sub>(t)的欧氏距离: d<sub>ik</sub> = \|s<sub>i</sub> - s<sub>k</sub>\| = √E<sub>s</sub>|e<sup>jθ<sub>i</sub></sup> - e<sup>jθ<sub>k</sub></sup>| = 2√E<sub>s</sub>|sin((θ<sub>i</sub> - θ<sub>k</sub>)/2)|
        *   常规MPSK的M个角度间隔均匀。相邻星座点的相位差是2π/M。最小欧氏距离d<sub>min</sub> = 2√E<sub>s</sub>sin(π/M)
        *   星座图示例 (2PSK, 4PSK, 8PSK) 见PDF。
    *   **产生:**  ~可视为两路正交ASK信号相加而成, 例如8PSK。
        *   a<sub>ic</sub>和a<sub>is</sub>的映射方法: θ<sub>i</sub> = (2i - 1)/8 π, i = 1, ..., 8; a<sub>ic</sub> = cosθ<sub>i</sub>∈{±0.924, ±0.383}, a<sub>is</sub> = sinθ<sub>i</sub>∈{±0.924, ±0.383}
    *   **功率谱密度:** g<sub>T</sub>(t)为矩形不归零脉冲, 且二进制序列等概且互不相关时, 有: P<sub>MPSK</sub>(f) = (E<sub>s</sub>/2){sinc<sup>2</sup>[(f - f<sub>c</sub>)T<sub>s</sub>] + sinc<sup>2</sup>[(f + f<sub>c</sub>)T<sub>s</sub>]}
    *   **带宽:** B = 2R<sub>s</sub> = 2R<sub>b</sub>/log<sub>2</sub>M
    *   **频带利用率:** η = R<sub>b</sub>/B = R<sub>b</sub>/(2R<sub>s</sub>) = (log<sub>2</sub>M)/2 bit/s/Hz
    *   **最佳接收:**
        *   接收框图, 包括相关器, 最佳检测器。
        *   观察矢量r = s<sub>i</sub> + n = [r<sub>1</sub>, r<sub>2</sub>] = [√E<sub>s</sub>a<sub>ic</sub> + n<sub>1</sub>, √E<sub>s</sub>a<sub>is</sub> + n<sub>2</sub>]
        *   θ<sub>r</sub> = arctan(r<sub>2</sub>/r<sub>1</sub>)
    *   **误符率:**
        *   P(e\|s<sub>1</sub>) = 1 - ∫<sub>-π/M</sub><sup>π/M</sup> p(θ<sub>r</sub>\|s<sub>1</sub>)dθ<sub>r</sub>
        *   P<sub>M</sub> = ∑<sub>i=1</sub><sup>M</sup> P(s<sub>i</sub>)P(e\|s<sub>i</sub>) ≈ 2Q(√(2log<sub>2</sub>M⋅E<sub>b</sub>/N<sub>0</sub>)⋅sin(π/M))
        *   误符号率曲线见PDF。
    
    ### MPSK系统
    
    *   随着M增加MPSK系统的抗噪能力是下降的, 从系统最佳设计考虑, 采用幅度相位联合调制的正交幅度调制。
    
    ### 6.15 MQAM (M-ary Quadrature Amplitude Modulation)
    
    *   **原理:** QAM由I/Q两路载波正交的双边带幅度调制叠加而成。
        *   s<sub>i</sub>(t) = a<sub>i,c</sub>g<sub>T</sub>(t)cos(2πf<sub>c</sub>t) - a<sub>i,s</sub>g<sub>T</sub>(t)sin(2πf<sub>c</sub>t), i = 1, 2, ..., M
        *   复包络: s<sub>i,L</sub>(t) = (a<sub>i,c</sub> + j⋅a<sub>i,s</sub>)g<sub>T</sub>(t)
        *   归一化正交基函数: f<sub>1</sub>(t) = √(2/E<sub>g</sub>)g<sub>T</sub>(t)cos(2πf<sub>c</sub>t), f<sub>2</sub>(t) = -√(2/E<sub>g</sub>)g<sub>T</sub>(t)sin(2πf<sub>c</sub>t)
        *   星座点: s<sub>i</sub> = (s<sub>i,1</sub>, s<sub>i,2</sub>) = (a<sub>i,c</sub>√(E<sub>g</sub>/2), a<sub>i,s</sub>√(E<sub>g</sub>/2))
    *   **特点:**
        *   基带脉冲g<sub>T</sub>(t)通常是矩形NRZ脉冲或者频谱为根号升余弦 (RRC) 特性的脉冲
        *   E<sub>g</sub>是基带脉冲g<sub>T</sub>(t)的能量
        *   QAM信号的带宽是基带脉冲g<sub>T</sub>(t)带宽的2倍 (默认假设数据独立等概)
    *   **星座图示例:** 见PDF。
        *   星座图可以是平面上的任意M个点, 一般设计为对称形状 (均值为零)
        *   星座点到原点的距离体现为已调信号的幅度, 星座点的相位体现为已调信号的相位, 故也称QAM为APK (幅相键控)
        *   MASK、MPSK是MQAM的特例
    *   **矩形星座的正交幅度调制 (QAM):**
        *   一般所称的MQAM指星座图为矩形的情形, 其水平方向、垂直方向是两个独立的ASK星座图。
        *   4QAM=QPSK=I/Q两个BPSK (2ASK)
        *   8QAM是2×4的矩形 (或4×2) = I路BPSK+Q路4ASK
        *   16QAM是4×4矩形 = I/Q两路4ASK
        *   32QAM是6×6矩形去掉4个能量最大的4个点
        *   64QAM是8×8矩形 = I/Q两路8ASK
        *   当M为4的整数幂时, 若星座图中的最大幅度 (离原点最远的距离) 为A, 则 E<sub>s</sub> = (A<sup>2</sup>/3)⋅(√(M) + 1)/(√(M) - 1), d<sub>min</sub><sup>2</sup>/E<sub>s</sub> = 6/(M - 1), d<sub>min</sub> = √(2A/(√(M) - 1))
        *   默认假设先验等概; 矩形星座更多是指M为4的整数幂情形
    *   **矩形QAM信号产生:** 见PDF中详细的系统框图。
    *   **功率谱密度:**
        *   基带采用矩形脉冲成形下MQAM复包络的单边功率谱密度
        *   已调信号主瓣带宽: B = 2R<sub>s</sub> = 2R<sub>b</sub>/log<sub>2</sub>M
        *   已调信号频谱效率: η = R<sub>b</sub>/B = (log<sub>2</sub>M)/2 bit/s/Hz
        *   功率谱密度与星座图设计无关 (只要均值为零, MQAM、MPSK、MASK功率谱密度相同)
        *   基带采用根升余弦 (RRC) 时MQAM复包络单边功率谱密度
        *   已调信号带宽: B = 2W = R<sub>s</sub>(1 + α) = R<sub>b</sub>(1 + α)/log<sub>2</sub>M
        *   已调信号频谱效率: η = R<sub>b</sub>/B = (log<sub>2</sub>M)/(1 + α) bit/s/Hz
        *   基带带宽: W = (R<sub>s</sub>/2)(1 + α) = (R<sub>b</sub>(1 + α))/(2log<sub>2</sub>M)
        *   基带频谱效率: R<sub>b</sub>/W = (2log<sub>2</sub>M)/(1 + α)
    *   **最佳接收:** 见PDF中详细的接收机框图。
        *   注1: 如果基带脉冲g<sub>T</sub>(t)不是矩形, 而是根升余弦, 此图中的积分器需要换成根升余弦匹配滤波器。
        *   注2: 如果星座图不是矩形, 图中的两个判决必须改成对的联合判决, 如同MPSK的解调器 (注意MPSK是一般MQAM的特例)
    *   **误符率 (symbol error rate):**
        *   矩形星座MQAM的SER: P<sub>e</sub><sup>QAM</sup> = 1 - (1 - P<sub>√M</sub><sup>ASK</sup>)<sup>2</sup>, 其中进制数为√M的MASK的SER为P<sub>√M</sub><sup>ASK</sup> = (1 - 1/√M)erfc(√(3log<sub>2</sub>M⋅E<sub>b</sub>/(2(M-1)N<sub>0</sub>)))
        *   MPSK与矩形星座MQAM的SER比较。信噪比较高时, erfc函数起主导作用。相同SER下, MPSK需要的信噪比 (E<sub>s</sub>/N<sub>0</sub>) 与矩形星座MQAM所需信噪比的比值为R<sub>M</sub> = (3/(M-1))/(2sin<sup>2</sup>(π/M))。高阶调制 (M>4) 下MQAM优于MPSK。
    
    ### 6.16 MFSK (M-ary Frequency Shift Keying)
    
    *   **表达式:**
        *   s<sub>i-MFSK</sub>(t) = √(2E<sub>s</sub>/T<sub>s</sub>)cos[2πf<sub>c</sub>t + 2πiΔft], i = 1, 2, ..., M, 0 ≤ t ≤ T<sub>s</sub>
        *   s<sub>i-MFSK</sub>(t) = Re[v<sub>i</sub>(t)e<sup>j2πf<sub>c</sub>t</sup>], where v<sub>i</sub>(t) = √(2E<sub>s</sub>/T<sub>s</sub>)e<sup>j2πiΔft</sup>
    *   **波形能量:** E<sub>s</sub> = ∫<sub>-∞</sub><sup>∞</sup> s<sub>i</sub><sup>2</sup>(t)dt
    *   **波形之间的互相关系数:** ρ<sub>mk</sub> = (1/E<sub>s</sub>)∫<sub>-∞</sub><sup>∞</sup> s<sub>m</sub>(t)s<sub>k</sub>(t)dt = (2/T<sub>s</sub>)∫<sub>0</sub><sup>T<sub>s</sub></sup> cos[2π(f<sub>c</sub> + kΔf)t]⋅cos[2π(f<sub>c</sub> + mΔf)t]dt = sinc[2(m-k)ΔfT<sub>s</sub>]
    *   **正交MFSK:** Δf = 1/(2T<sub>s</sub>), ρ<sub>km</sub> = 0
    *   **矢量表示:**
        *   f<sub>i</sub>(t) = √(2/T<sub>s</sub>)cos(2π(f<sub>c</sub> + iΔf)t), i = 1, ..., M
        *   s<sub>i</sub>(t) = √E<sub>s</sub>f<sub>i</sub>(t)
        *   s<sub>1</sub> = (√E<sub>s</sub>, 0, 0, ..., 0), s<sub>2</sub> = (0, √E<sub>s</sub>, 0, ..., 0), ..., s<sub>M</sub> = (0, 0, ..., 0, √E<sub>s</sub>)
        *   d<sub>kn</sub> = √(2E<sub>s</sub>), ∀k, n
    *   **带宽和频带利用率:**
        *   带宽: B = (M-1)Δf + 2/T<sub>s</sub> ≈ M/(2T<sub>s</sub>) = MR<sub>s</sub>/2 = MR<sub>b</sub>/(2log<sub>2</sub>M)
        *   频带利用率: η = R<sub>b</sub>/B = (2log<sub>2</sub>M)/M bit/s/Hz
    
    ### MFSK系统
    
    *   随M增加, MFSK系统带宽增加, 抗噪性能变好
    
    ### 6.17 M进制数字调制系统比较
    
    *   **不同维数的数字调制:**
        *   一维调制: OOK, BPSK, MASK
        *   二维调制 (I/Q正交): MPSK, MQAM
        *   二维调制 (频率正交): 2FSK
        *   多维调制 (频率正交): MFSK
    *   **相干调制和非相干调制:**
        *   只能相干解调: BPSK, QPSK, OQPSK, MASK, MPSK, MQAM
        *   支持非相干解调: OOK, 2FSK, 2DPSK, DQPSK, MFSK
    *   **不同调制方式的频谱效率:** 见PDF中表格。
    *   **MASK/MPSK/MQAM比较:**
        *   相同点: R<sub>b</sub>和M相同时, 占用带宽相同。主瓣宽度都是2R<sub>s</sub> = 2R<sub>b</sub>/log<sub>2</sub>M
        *   固定R<sub>b</sub>, 增大M时: 带宽减小——频带利用率 (有效性) 提高; 误码率上升——可靠性降低 (相同E<sub>b</sub>/N<sub>0</sub>)。用可靠性换取有效性。
        *   三者的误码性能不同
    *   **结论:** 实际中根据需要选择
        *   常用:
            *   当M小于8时, MPSK
            *   当M大于8时, MQAM
    
    ##  补充说明
    
    这份笔记力求涵盖课程内容的所有重要知识点, 并尽可能地进行解释和说明。由于原始材料是图像OCR而来, 难免存在一些错误和遗漏, 需要您在使用过程中根据上下文进行判断和修正。
    
    希望这份笔记对您的学习有所帮助! 如果有任何疑问, 欢迎随时提出。