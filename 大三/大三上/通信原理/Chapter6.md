# 北京邮电大学 - 带宽数字信号传输学习笔记

## Chapter 6: Bandpass Transmission of Digital Signals (带宽数字信号传输)

### Introduction (简介)

*   **Digital Modulation (数字调制)**
    *   Binary signal modulation and M-ary signal modulation schemes (二进制信号调制和M进制信号调制方案)
    *   Linear modulation and nonlinear modulation (线性调制和非线性调制)
    *   Memoryless modulation and memory modulation (无记忆调制和有记忆调制)
*   **Modulation schemes (调制方案)**
    *   Amplitude Shift Keying (ASK) (振幅键控)
    *   Frequency Shift Keying (FSK) (频移键控)
    *   Phase Shift Keying (PSK) (相移键控)
    *   Quadrature Amplitude Modulation (QAM) (正交幅度调制)

### Sinusoidal Carrier Modulation of Binary Digital Signals (二进制数字信号的正弦载波调制)

#### On-Off Keying (OOK/2ASK) (开关键控)

*   **OOK Signal (OOK信号)**
    *   数学表达式和时域波形，包含脉冲成型滤波器 (Pulse shaping filter) 和二进制序列 (Binary Sequence) 的概念。
    *   公式： `s_OOK(t) = Ab(t)cos(ω_ct) = A[∑_n a_n g_T(t-nT_b)]cos(ω_ct), a_n ∈ {0,1}`
*   **Power Spectral Density (PSD) of OOK Signal (OOK信号的功率谱密度)**
    *   公式: `P_s(f) = (A^2/4)[P_b(f-f_c) + P_b(f+f_c)]`
    *   图形表示和带宽 (Bandwidth) 计算： `B = 2W = 2R_b = 2/T_b`，其中 `W` 是基带信号 `b(t)` 的带宽。
*   **Optimal Reception with AWGN (加性高斯白噪声下的最佳接收)**
    *   **Matched Filter (匹配滤波器)**
        *   公式：`h(t) = s_1(T_b - t) = Acos(2πf_c(T_b - t)), 0 ≤ t ≤ T_b`
    *   **Optimal reception through AWGN channel (AWGN信道下的最佳接收)**
        *   当发送 "1" 时，接收信号 `r(t) = s_1(t) + n_w(t)`，输出 `y(t)` 的计算。
        *   等效基带分析 (Equivalent baseband analysis)
        *   采样时刻 `t = T_b` 的判决变量 `y(T_b)`
        *   判决门限 (Decision threshold)：`V_T = E_1/2`
        *   平均误码率 (Average BER)：`P_b = Q(√(E_b/N_0))`
    *   **Coherent Demodulation (相干解调):** 与匹配滤波器接收等效。
    *   **Noncoherent Demodulation (非相干解调):** 针对载波相位随机的情况。
        *   判决变量 (Decision variable): `v = |y_L(T_b)|`
        *   判决门限: `V_T = E_1/2`
        *   在高信噪比 (SNR) 下的近似分析和误码率计算。

#### Binary Frequency Shift Keying (2FSK) (二进制频移键控)

*   **2FSK Signal with Discontinuous Phases (相位不连续的2FSK信号)**
    *   数学表达式和时域波形。
    *   定义中心频率 `f_c` 和频偏 `Δf`。
    *   公式：`s_FSK(t) = { Acos(2πf_1t), 0 ≤ t ≤ T_b; Acos(2πf_2t), 0 ≤ t ≤ T_b`
*   **2FSK Signal with Continuous Phase (相位连续的2FSK信号)**
    *   使用压控振荡器 (VCO) 产生信号，数学表达式，复包络 (complex envelope) 和相位 (phase) 的概念。
    *   公式：`s_FSK(t) = Acos[2πf_ct + 2πk_f ∫(-∞,t) b(τ)dτ] = Re[v(t)e^(j2πf_ct)]`
*   **Nominal Correlation Coefficient (标称相关系数)**
    *   `s_1(t)` 和 `s_2(t)` 的相关系数 `ρ_12` 的计算。
    *   正交条件：`ρ_12 = 0`，最小频率间隔 `Δf = 1/(2T_b)`。
*   **PSD of 2FSK Signals (2FSK信号的功率谱密度)**
    *   连续相位2FSK信号的旁瓣衰减规律：`1/f^4`。
    *   非连续相位2FSK信号的旁瓣衰减规律：`1/f^2`。
    *   带宽: `B_FSK = 2Δf + 2W`，其中 `W` 是基带信号带宽。
*   **Optimal Reception of Orthogonal 2FSK Signal through AWGN Channel (AWGN信道下正交2FSK信号的最佳接收)**
    *   匹配滤波器和相干解调的框图和判决准则。
    *   误码率计算: `P_b = Q(√(E_b/N_0))`
    *   随机载波相位下的最佳接收: 包络检波 (Envelope detector)

#### Binary Phase Shift Keying (2PSK/BPSK) (二进制相移键控)

*   **BPSK Signal (BPSK信号)**
    *   数学表达式，时域波形，包含脉冲成型滤波器。
    *   公式：`s_2PSK(t) = A[∑_n a_n g_T(t-nT_b)]cos(ω_ct), a_n ∈ {+1, -1}`
*   **Average PSD of BPSK Signal (BPSK信号的平均功率谱密度)**
    *   公式: `P_2PSK(f) = (A^2/4)[P_b(f-f_c) + P_b(f+f_c)]`
    *   带宽: `B = 2W = 2R_b = 2/T_b`
*   **Optimal Reception of 2PSK Signal through AWGN Channel (AWGN信道下2PSK信号的最佳接收)**
    *   匹配滤波器解调和相干解调的框图。
    *   误码率: `P_b = (1/2)erfc(√(E_b/N_0))`
    *   理想带通信道下的最佳接收。

#### Carrier Synchronization (载波同步)

*   **Square Loop Method (平方环法)**
    *   框图，频率分频器 (Frequency divider) 的输入和输出。
    *   相位模糊 (Phase Ambiguity) 问题。
*   **COSTAS Loop Method (科斯塔斯环法)**
    *   框图，各点信号的数学表达式。
    *   相位模糊问题。

#### Differential Phase Shift Keying (DPSK) (差分相移键控)

*   **DPSK Modulation (DPSK调制)**
    *   解决相位模糊问题的有效方法。
    *   框图，包含模2加法 (mod 2 addition)，双极性NRZ序列 (Bipolar NRZ sequence)。
    *   `Δθ = θ_n - θ_(n-1)` 的定义。
*   **DPSK Signal (DPSK信号)**
    *   DPSK信号波形 (DPSK signal waveform)。
*   **Demodulation of DPSK Signal (DPSK信号的解调)**
    *   **Differential Coherent Demodulation (差分相干解调):** 也称为非相干解调。
        *   框图，判决规则。
    *   **Coherent Demodulation (相干解调):**
        *   框图，存在相位模糊，但不引入检测错误。
    *   **Average BER Analysis (平均误码率分析):**
        *   差分相干解调: `P_b = (1/2)exp(-E_b/N_0)`
        *   相干解调: `P_ed ≈ 2P_b` (当 `P_b` 很小时)

### Quadrature Phase Shift Keying (QPSK) (正交相移键控)

*   **QPSK Signal (QPSK信号)**
    *   数学表达式：`s_i(t) = Acos(ω_ct + θ_i), i = 1,2,3,4, 0 ≤ t ≤ T_s`
    *   相位 `θ_i` 的两种模式 (Mode A 和 Mode B)。
    *   QPSK 调制: `s_i(t)` 可以分解为同相分量 (inphase component) `I(t)` 和正交分量 (quadrature component) `Q(t)`。
    *   框图，包含串/并转换器 (S/P convertor)。
*   **Gray Coding (格雷编码):** 相邻符号之间只有一位不同，降低误码率。
*   **PSD of QPSK Signal (QPSK信号的功率谱密度)**
    *   是两个正交BPSK信号功率谱的和。
    *   公式和图形表示。
*   **QPSK Demodulation (QPSK解调)**
    *   最佳接收 (with AWGN): 匹配滤波器 (MF) 和相干解调。
    *   误码率: `P_b = (1/2)erfc(√(E_b/N_0)) = Q(√(2E_b/N_0))`
    *   理想带通信道下的最佳接收。

#### Offset QPSK (OQPSK) (偏移正交相移键控)

*   **Constant Envelope (恒包络):** 理想QPSK信号具有恒包络。
*   **Variable Envelope Problem (包络可变问题):** 包络变化可能导致更高的PSD旁瓣。
    *   原因：大相位偏移 (Large phase shift)，带限信道 (Band-limited channel)。
*   **Offset QPSK (OQPSK):** 处理QPSK调制相位偏移问题的有效方案。
    *   调制框图，`I(t)` 和 `Q(t)` 信号的时延关系。
    *   信号波形，避免了180度的相位跳变。
    *   PSD 与 QPSK 相同。
    *   最佳解调。

### M-ary Digital Modulation (M进制数字调制)

#### Introduction (简介)

*   **M-ary Digital Modulation (M > 2) (M进制数字调制)**
    *   提高频谱效率 (Improve spectrum efficiency)。
    *   通过增加信号的平均功率来保证传输的可靠性 (Ensure the reliability of transmission through increasing the average power of signal.)
*   **General M-ary Modulations (常见的M进制调制)**
    *   2PSK, QPSK, 8PSK, etc.
    *   当 M > 8 时, QAM 比 PSK 性能更好, 例如 16QAM, 32QAM, 64QAM, etc.

#### Vector Representation of Digital Modulation Signals (数字调制信号的矢量表示)

*   使用多维向量表示M进制信号。
*   可以简化信号的产生和解调。
*   可以更容易地计算误码率。
*   基于正交矢量空间理论 (orthogonal vector space theory) 和正交信号空间理论 (orthogonal signal space theory)。

#### Orthogonal Vector Space (正交矢量空间)

*   信号的几何表示 (The geometric representation of signals): 将任意信号 `V` 表示为 `N` 个正交基函数的线性组合。
    *   公式: `V = ∑_(i=1)^N v_i e_i`
    *   `e_i` 是单位向量 (unit vector), `v_i` 是 `V` 在 `e_i` 上的投影。
*   实信号 `s(t)` 的能量 (energy) 表示: `E_s = ∫(-∞,∞) s^2(t)dt`
*   `N` 个归一化正交基函数 (normalized orthogonal basis functions): `{f_n(t), n = 1,2,…,N}`
    *   公式: `∫(-∞,∞) f_n(t)f_m(t)dt = { 0, m≠n; 1, m=n`
*   使用 `{f_n(t)}` 的线性组合来近似表示信号 `s(t)`: `ŝ(t) = ∑_(n=1)^N s_n ⋅ f_n(t)`
*   `s = [s_1, s_2,..., s_N]` 可以看作是N维信号空间中的一个向量。
*   **Two Parameters Related to BER (与误码率相关的两个参数)**
    *   **Cross-correlation Coefficient (互相关系数):** `ρ_mk`
        *   公式: `ρ_mk = (1/√(E_m E_k)) ∫(-∞,∞) s_m(t)s_k(t)dt`
        *   表示两个信号的相似度。
    *   **Euclidean Distance (欧氏距离):** `d_km`
        *   公式: `d_km = (∫(-∞,∞) [s_m(t) - s_k(t)]^2 dt)^(1/2)`
        *   也用于评估两个信号的相似度。

#### Statistical Decision Theory (统计判决理论)

*   假设 `s_i(t)` (i=1,2,…,M) 以概率 `P(s_i)` (先验概率, Priori Probability) 发送，并受到加性高斯白噪声 `n_w(t)` 的干扰。接收信号表示为 `r(t) = s_i(t) + n_w(t)`。
*   接收端的判决就是要确定发送的是哪个 `s_i(t)`。
*   **统计判决理论 (Statistical Decision Theory):** 根据最小平均误码率准则设计最佳接收。
*   **Definitions of Probabilities (概率的定义)**
    *   **A Priori Probability (先验概率):** 发送每个符号的概率, 记为 `P(s_i)`.
    *   **Transition Probability (转移概率):** 在发送 `s_i` 的条件下接收到 `r` 的条件概率, 记为 `P(r|s_i)`.
    *   **Likelihood Function (似然函数):** 连续 `r` 的概率密度函数 (PDF) `p(r|s_i)`.
    *   **A Posterior Probability (后验概率):** 接收到 `r` 的条件下发送 `s_i` 的概率, 记为 `P(s_i|r)`.
    *   **Observation Vector (观测矢量):** `r = [r_1,...,r_N]`, `r_i` 是判决变量 `r(T_s)` 在第 `i` 个基函数 `f_i(t)` 上的投影。
*   **Decision Criteria (判决准则)**
    *   **Maximum a Posterior Probability (MAP) Criterion (最大后验概率准则):**
        *   选择具有最高后验概率的符号作为发送信号。
        *   该准则等效于使用具有AWGN的最小SER准则。
        *   也等效于在AWGN下基于判决区域进行判决。
    *   **Maximum Likelihood (ML) Criterion (最大似然准则):**
        *   选择具有最高似然概率的符号作为发送信号。
        *   在先验概率相等的情况下，ML准则等效于MAP准则。
*   **The Optimal Decision (最佳判决)**
    *   **Task 1:** 选择合适的判决准则 (MAP准则)。
    *   **Task 2:** 判决区域的最佳划分。
    *   **Task 3:** 观察观测矢量 `r`。如果 `r` 位于第 `i` 个判决区域内，则选择第 `i` 个符号作为发送信号。
    *   最佳判决使平均错误判决概率 `P_e` 最小化。
*   **Formulation of the MAP Criterion (MAP准则的公式化)**
    *   `ŝ = arg max_(s_i) P(s_i|r) = arg max_(s_i) P(s_i)p(r|s_i)`
*   **Formulation of the ML Criterion (ML准则的公式化)**
    *   `ŝ = arg max_(s_i) p(r|s_i)`

#### Optimal Reception of M-ary Digital Modulation Signals with AWGN (M进制数字调制信号在AWGN下的最佳接收)

*   `r(t)` 的矢量表示: `r = s_i + n`
*   `r_k` 的统计独立性 (statistical independence)。
*   `r` 的分布 (distribution): 高斯分布。
*   根据 `r` 对发送信号进行判决: MAP 或 ML 准则。
*   等效最佳接收机 (Equivalent optimal receiver)

#### MASK (多进制振幅键控)

*   **MASK Modulation (MASK调制)**
    *   框图，包含二进制到M进制转换，脉冲成型滤波器。
    *   公式: `s_MASK(t) = b(t)Acos(ω_ct) = [∑_n a_n g_T(t-nT_s)]Acos(ω_ct)`
*   **PSD of MASK Signal (MASK信号的功率谱密度)**
    *   公式和图形表示。
    *   主瓣宽度 (main lobe width): `2R_s`
    *   频率效率 (Frequency efficiency): `η = R_b/B`
*   **Orthogonal Expansion and Vector Representation of MASK Signal (MASK信号的正交展开和矢量表示)**
    *   `s_i(t)` 的表达式。
    *   `f_1(t)` 的表达式。
    *   矢量表示: `s_i = [s_i]`
    *   星座图 (Constellation) 示例 (8ASK)。
*   **Optimal Reception of MASK Signal (MASK信号的最佳接收)**
    *   匹配滤波器和ML准则。
*   **Error Decision Probability (错误判决概率)**
    *   `M=4` 的示例。
    *   一般情况下的 `P_M` 和 `P_b` 公式。

#### MPSK (多进制相移键控)

*   **MPSK Modulation (MPSK调制)**
    *   公式: `s_i(t) = g_T(t)cos[2πf_ct + 2π(i-1)/M]`
    *   `s_i(t)` 可以分解为 `a_(ic)` 和 `a_(is)` 的形式。
*   **The Vector Representation of MPSK Signal (MPSK信号的矢量表示)**
    *   `f_1(t)` 和 `f_2(t)` 的表达式。
    *   矢量表示: `s = [s_(i1), s_(i2)]`
    *   星座图。
*   **The Generation of MPSK Signal (MPSK信号的产生)**
    *   可以看作是两个 M/2 ASK 信号的和。
    *   8PSK 示例。
*   **Average PSD of MPSK Signal (MPSK信号的平均功率谱密度)**
    *   公式和图形表示。
*   **Optimal Reception of MPSK Signal (MPSK信号的最佳接收)**
    *   匹配滤波器。
*   **SER of MPSK Signal (MPSK信号的符号差错率)**
    *   公式和图形表示。

#### MQAM (多进制正交幅度调制)

*   **MQAM Modulation (MQAM调制)**
    *   公式: `s_QAM(t) = a_(ic)g_T(t)cos(ω_ct) - a_(is)g_T(t)sin(ω_ct)`
    *   可以表示为复数形式。
*   **Constellation of MQAM Signal (MQAM信号的星座图)**
    *   圆形星座 (Circular constellation) 和矩形星座 (Rectangular constellation)。
*   **The Generation of MQAM Signal with Rectangular Constellation (具有矩形星座的MQAM信号的产生)**
    *   框图。
*   **Constellation of 16QAM Signal (16QAM信号的星座图)**
*   **Average PSD of MQAM Signal (MQAM信号的平均功率谱密度)**
    *   是同相信号和正交信号的PSD之和。
    *   公式和图形表示。
*   **Optimal Reception of MQAM Signal with Rectangular Constellation (具有矩形星座的MQAM信号的最佳接收)**
    *   匹配滤波器。
*   **SER (符号差错率)**
    *   公式。
*   **Performance Comparison between MQAM and MPSK Signal (MQAM和MPSK信号的性能比较)**
    *   `R_M` 的定义和计算。
    *   MQAM 优于 MPSK。

#### MFSK (多进制频移键控)

*   **MFSK Signal (MFSK信号)**
    *   公式: `s_(i-MFSK)(t) = √(2E_s/T_s) cos[2πf_ct + 2πiΔft] = Re[v_i(t)e^(j2πf_ct)]`
*   **Symbol Energy (符号能量)**
    *   `E_s` 的计算。
*   **Normalized Correlation Coefficient (归一化相关系数)**
    *   `ρ_mk` 的计算。
    *   正交 MFSK (Orthogonal MFSK): `Δf = 1/(2T_s)`
*   **The Vector Representation of MFSK Signal (MFSK信号的矢量表示)**
    *   `f_i(t)` 的表达式。
    *   矢量表示和图形表示。
*   **Average PSD of MFSK Signal (MFSK信号的平均功率谱密度)**
    *   公式和图形表示。
*   **The Optimal Reception of Orthogonal MFSK Signal (正交MFSK信号的最佳接收)**
    *   匹配滤波器。
*   **SER Analysis of MFSK Reception (MFSK接收的SER分析)**
    *   `P_M` 的计算。
    *   `P_b` 的近似计算。
    *   `M` 增大导致带宽增加和SER降低，需要在效率和可靠性之间进行权衡。

这份学习笔记涵盖了 PDF 文档中的所有主要知识点，并以中文进行了适当的解释。希望对您学习《带宽数字信号传输》有所帮助!