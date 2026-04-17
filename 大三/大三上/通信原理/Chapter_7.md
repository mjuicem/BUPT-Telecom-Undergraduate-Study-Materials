Okay, 以下是使用了 LaTeX 公式格式的学习笔记，力求清晰、完整并包含所有知识点：

# 通信原理 第7章

## 目录

*   **时分复用 (Time Division Multiplexing)**
*   **标准PCM语音编码 (Pulse Code Modulation)**
*   **模拟信号的数字化 (Analog to Digital Conversion)**
    *   采样定理 (Sampling Theorem)
*   **量化 (Quantization)**

## 时分复用 (Time Division Multiplexing)

*   **定义:** 将多路信号复合为一路之后通过同一个信道传输。
*   **原理:** 将时间分成帧 (frame)，将每个帧划分成多个时隙 (time slot)，分配给不同信源。
*   **组成:**
    *   **信源 (Source):**  产生需要传输的信号。
    *   **信宿 (Destination):** 接收信号。
    *   **复用器 (Multiplexer):** 将多路信号复合为一路。
    *   **解复用器 (Demultiplexer):** 将一路信号分解为多路。
    *   **调制器 (Modulator):** 将信号调制到信道上。
    *   **解调器 (Demodulator):** 从信道上解调信号。
    *   **信道 (Channel):** 信号传输的媒介。
*   **特点:**
    *   时分复用的输出速率是输入速率之和。
        *   公式：$R = R_1 + R_2 + \dots + R_N$ (其中 $R$ 为总速率，$R_1, R_2, \dots, R_N$ 为各路信号速率)
    *   把时间轴分割成帧。
    *   把帧分割成 $N$ 个时隙。
    *   一个信源占用所有帧中位置固定的一个时隙。
    *   时分复用的总速率等于各信源速率之和。
*   **示例:**
    *   4 个信源，每个速率 40bit/s，帧长 1s，每帧 4 个 250ms 时隙，每个信源在时隙内传输 40 个比特，总速率 160bit/s。
    *   32 路话音，每路 8kHz 采样，A 律十三折线编码，8 比特，速率 64kbit/s，帧长 125µs，每帧 32 个时隙，每个时隙 3.90625µs，总速率 2048kbit/s。
    *   3 个信源，速率 10、10、20bit/s，帧长 1s，每帧 3 个时隙，长度 250ms、250ms、500ms，总速率 40bit/s。

## 标准PCM语音编码 (Pulse Code Modulation)

*   **定义:** 电话信号数字化的一个国际标准。
*   **参数:**
    *   **电话信号频带 (Frequency Band):** 300~3400Hz
    *   **采样率 (Sampling Rate):** 8kHz
    *   **量化 (Quantization):** 每个样值按 **A 律十三折线编码 (A-law companding)** 规则编为 8 比特。
    *   **最终速率 (Bit Rate):** 64kbit/s
*   **A 律十三折线编码:**
    *   属于**对数量化 (Logarithmic Quantization)**，用于解决输入信号的动态范围 (峰均比) 过大的问题。
    *   **非均匀量化 (Non-uniform Quantization):** 小信号量化更细，大信号量化相对较粗。
    *   **编码规则:** 每个样值编为 8 比特 (bit)。
        *   **$b_1$:** 极性码 (Sign Bit)，$b_1 = 0$ 表示负 (-A)，$b_1 = 1$ 表示正 (+A)。
        *   **$b_2b_3b_4$:** 段落码 (Segment Code)，表示信号幅度所在的段落，共 8 个段落。
        *   **$b_5b_6b_7b_8$:** 段内码 (Level Code within a Segment)，表示信号在段落内的具体位置，每个段落分为 16 个等级。
    *   **段落码划分 (从正半轴解释):**
        *   $b_2b_3b_4 = 111$: $[A/2, A]$
        *   $b_2b_3b_4 = 110$: $[A/4, A/2)$
        *   $b_2b_3b_4 = 101$: $[A/8, A/4)$
        *   $b_2b_3b_4 = 100$: $[A/16, A/8)$
        *   $b_2b_3b_4 = 011$: $[A/32, A/16)$
        *   $b_2b_3b_4 = 010$: $[A/64, A/32)$
        *   $b_2b_3b_4 = 001$: $[A/128, A/64)$
        *   $b_2b_3b_4 = 000$: $[0, A/128)$

*   **总结:**
    *   PCM 语音编码是电话语音的一个经典国际标准，属于对数量化的一种，可以良好解决电话信号动态范围过大的问题。
    *   8kHz 采样、8 比特量化、总速率是 64kbit/s。
    *   采用 A 律十三折线量化编码：8 比特分为极性码、段落码、段内码。
    *   绝对值分 8 段，段落长从大到小按 2 倍递减。
    *   段内分为均匀 16 段。

## 模拟信号的数字化 (Analog to Digital Conversion)

*   **目的 (Objective):** 将模拟波形 $x(t)$ 变成比特序列 (bit sequence)。
*   **方法 (Method):**
    1. **采样 (Sampling):** 将模拟波形 $x(t)$ 映射为实数序列 $\{x_n\}$。
    2. **量化 (Quantization):** 将每个实数 $x_n$ 映射为若干比特。

### 采样定理 (Sampling Theorem)

*   **函数映射为实数序列:**
    *   **原理:** 将函数 $x(t)$ 表示成以实数 $\{x_n\}$ 为参数的表达式。
    *   **例 1:** 任意直线 $x(t) = at + b$ 可以映射到两个实数 $\{a, b\}$。
    *   **例 2:** 任意正弦波 $x(t) = A_m \cos(2\pi f_mt + \theta_m)$ 可以映射到三个实数 $\{A_m, f_m, \theta_m\}$。
    *   **例 3:** 任意时间受限的函数 $x(t)$ 在闭区间 $[-T/2, T/2]$ 之外为零，可展开成傅里叶级数：
        $$
        x(t) = \sum_{n=-\infty}^{\infty} x_n \cdot e^{j2\pi nt/T}
        $$
        其中
        $$
        x_n = \frac{1}{T} \int_{-T/2}^{T/2} x(t) \cdot e^{-j2\pi nt/T} dt
        $$
        也可写成：
        $$
        x(t) = x_0 + \sum_{n=0}^{\infty} 2 \cdot x_n^c \cdot \cos(2\pi nt/T) - \sum_{n=0}^{\infty} 2 \cdot x_n^s \cdot \sin(2\pi nt/T)
        $$
        其中 $x_n^c$ 和 $x_n^s$ 分别是 $x_n$ 的实部和虚部。
    *   **例 4:** 任意频带受限的函数 $x(t)$，其频谱 $X(f)$ 在闭区间 $[-W, W]$ 之外为零，可将频谱展开成傅里叶级数：
        $$
        X(f) = \sum_{n=-\infty}^{\infty} a_n \cdot e^{j2\pi nf/2W}
        $$
        其中
        $$
        a_n = \frac{1}{2W} \int_{-W}^{W} X(f) \cdot e^{-j2\pi nf/2W} df
        $$

*   **奈奎斯特采样定理 (Nyquist Sampling Theorem):**
    *   如果信号 $x(t)$ 的带宽严格受限，则可将 $x(t)$ 展开成一个以 sinc 函数为脉冲形状的 PAM (Pulse Amplitude Modulation) 信号。
    *   此 PAM 的幅度序列正好是 $x(t)$ 的采样值序列。
    *   接收端可以根据采样值序列，通过插值算法 (Interpolation Algorithm) 恢复原信号。
    *   数学表示：
        $$
        x_n = x(nT_s)
        $$
        $$
        x(t) = \sum_{n=-\infty}^{\infty} x_n \cdot \text{sinc}\left(\frac{t - nT_s}{T_s}\right)
        $$
        其中：
        *   $T_s$ 为采样周期 (Sampling Period)。
        *   $f_s = 1/T_s$ 为采样频率 (Sampling Rate)。
        *   $\text{sinc}(x) = \frac{\sin(\pi x)}{\pi x}$ 为辛格函数。

*   **时域和频域的关系:**
    *   时域理想采样信号 $x_s(t) = d(t)x(t)$，其中 $d(t) = \sum_{n=-\infty}^{\infty} \delta(t - nT_s)$ 为周期冲激序列。
    *   周期冲激序列的傅里叶变换为：
        $$
        D(f) = \frac{1}{T_s} \sum_{k=-\infty}^{\infty} \delta(f - \frac{k}{T_s})
        $$
    *   时域理想采样后，频域是周期性搬移：
        $$
        X_s(f) = \frac{1}{T_s} \sum_{k=-\infty}^{\infty} X(f - \frac{k}{T_s})
        $$
    *   频域周期性搬移的间隔就是采样率 $f_s$。
    *   如果频域周期性搬移的间隔 $f_s$ 满足 $f_s \ge 2W$ (W 为信号带宽)，理想采样后的频谱将无交叠。
    *   如果搬移间隔 $f_s$ 小于 $2W$，将发生频谱交叠。

*   **带通信号的采样 (Sampling of Bandpass Signals):**
    *   **一般情况:** 如果带通信号的最高频率 $f_H$ 是带宽 $B$ 的整数倍，即 $f_H = kB$，则最小采样率是带宽的 2 倍，即 $f_s = 2B$。此时搬移间隔 $nf_s = 2f_H$, $(n-1)f_s = 2f_L = nf_s - 2B$。
    *   **特殊情况:** 如果最高频率 $f_H$ 不是带宽 $B$ 的整数倍，将它凑成整数倍 $f_H'$ 的情形，即 $f_H' = nB'$ 且 $B' > B$。此时最小采样率 $f_s = 2B' = 2f_H / n$。
    *   **插值算法:** 先构造理想采样信号 $x_s(t)$，然后通过带通滤波器。

## 量化 (Quantization)

*   **定义:** 将实数序列 $\{x_n\}$ 变换成比特序列 $\{b_n\}$ 的过程。
*   **分类:**
    *   **标量量化 (Scalar Quantization):** 将 $\{x_n\}$ 中的元素逐一处理。
    *   **矢量量化 (Vector Quantization):** 按组处理。
*   **量化编码:** 将每个 $x_n$ 的可能取值范围分割成 $M = 2^b$ 个区间，对这些区间做二进制整数编号，从而使 $x_n$ 变成了 $b$ 个比特。
*   **量化函数 (Quantization Function):** $y = Q(x)$
    *   是一个阶梯函数 (Step Function)。
    *   每个区间对应一个输出，可以表示为：$y = Q(x) = y_k, x \in (x_{k-1}, x_k), k = 1, 2, \dots, M$
*   **参数:**
    *   **量化级数 (Number of Quantization Levels):** $M = 2^b$
    *   **量化比特数 (Number of Quantization Bits):** $b = \log_2 M$
    *   **量化边界 (Quantization Boundaries):** $x_0, x_1, \dots, x_M$
    *   **量化区间 (Quantization Intervals):** $(x_{k-1}, x_k)$
    *   **量化间隔 (Quantization Step Size):** $\Delta_k = x_k - x_{k-1}$
    *   **量化电平 (Quantization Levels):** $y_1, y_2, \dots, y_M$
*   **量化误差 (Quantization Error):** $e_q = y - x$
    *   量化输出可以理解为：量化输出叠加了量化误差，也称 $e_q$ 为**量化噪声 (Quantization Noise)**。
*   **量化信噪比 (Quantization Signal-to-Noise Ratio):**
    $$
    \text{SNR}_q = \frac{S}{N_q} = \frac{E[x^2]}{E[e_q^2]}
    $$
    其中：
    *   $S$ 为量化输入功率： $S = E[x^2] = \int_{-\infty}^{\infty} x^2 p(x) dx$
    *   $N_q$ 为量化噪声功率：$N_q = E[e_q^2] = \int_{-\infty}^{\infty} (y - x)^2 p(x) dx = \sum_{k=1}^{M} \int_{x_{k-1}}^{x_k} (y_k - x)^2 p(x) dx$
    *   $p(x)$ 为 $x$ 的概率密度函数。
*   **均匀量化 (Uniform Quantization):**
    *   量化间隔相等，即 $\Delta_k = \Delta = \frac{2A}{M}$，其中 $A$ 为信号幅度范围。
    *   量化电平是区间中点，即 $y_k = \frac{x_k + x_{k-1}}{2} = y_{k-1} + \Delta = -A - \frac{\Delta}{2} + k\Delta$。
    *   如果是均匀量化器，如果输入是均匀分布，那么量化信噪比是量化级数的平方。
        *   推导：假设 $x$ 在 $[-A, A]$ 内均匀分布，则 $S = E[x^2] = \int_{-A}^{A} x^2 \cdot \frac{1}{2A} dx = \frac{A^2}{3}$。量化误差 $e_q$ 在 $[-\Delta/2, \Delta/2]$ 内均匀分布，则 $N_q = E[e_q^2] = \frac{\Delta^2}{12} = \frac{1}{12} (\frac{2A}{M})^2 = \frac{A^2}{3M^2}$。因此，$\frac{S}{N_q} = M^2 = 2^{2b} = 6b \text{ dB}$。
    *   量化比特数每增加 1，量化信噪比提高 6dB。
*   **最佳量化 (Optimal Quantization):**
    *   目标：使量化信噪比最大。
    *   **推导:** 量化信噪比公式中的分子 $S = E[x^2]$ 与量化函数 $Q$ 无关，因此最大化信噪比等价于最小化分母 $N_q = E[e_q^2]$。通过对 $N_q$ 分别关于 $x_k$ 和 $y_k$ 求偏导并令其为零，可以得到 Max-Lloyd 量化器的条件。
    *   **Max-Lloyd 量化器:**
        *   量化边界应为两个相邻量化电平的中点：
            $$
            \frac{\partial N_q}{\partial x_k} = (y_k - x_k)^2 p(x_k) - (y_{k+1} - x_k)^2 p(x_k) = 0
            $$
            $$
            \Rightarrow x_k = \frac{y_k + y_{k+1}}{2}
            $$
        *   量化电平应位于对应量化区间的概率质心上：
            $$
            \frac{\partial N_q}{\partial y_k} = \int_{x_{k-1}}^{x_k} 2(y_k - x) p(x) dx = 0
            $$
            $$
            \Rightarrow y_k = \frac{\int_{x_{k-1}}^{x_k} x p(x) dx}{\int_{x_{k-1}}^{x_k} p(x) dx}
            $$
            $$
            \Rightarrow y_k = E[x | x \in (x_{k-1}, x_k)]
            $$
    *   **结论:** 当量化器的输入为均匀分布时，均匀量化是最优的。

希望这份使用了 LaTeX 公式格式的学习笔记能让你更清晰地理解通信原理第七章的内容！