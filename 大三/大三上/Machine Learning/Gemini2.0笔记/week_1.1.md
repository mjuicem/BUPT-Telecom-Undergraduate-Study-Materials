好的，以下是根据PDF文件整理归纳的学习笔记，其中包含了重要定义的中英文对照，英文部分为PDF原文：

## CBU5201 - 机器学习 学习笔记 (中英对照版)

**第一部分：课程概述**

*   **课程名称:** CBU5201 - 机器学习 (Machine Learning)
*   **授课机构:** 伦敦玛丽女王大学 电子工程与计算机科学学院 (School of Electronic Engineering and Computer Science, Queen Mary University of London)
*   **授课教师:** Dr Chao Liu
*   **学习目标:**
    1. 理解机器学习的原理、范围和应用。
    2. 掌握机器学习分类法，提出有意义的问题并选择合适的技术解决问题。
    3. 比较不同机器学习技术的优缺点。
    4. 应用方法论构建和评估机器学习解决方案。
    5. 独立学习并自信应用新的机器学习技术。
    6. 批判性分析机器学习应用报告和伦理问题。
    7. 理解模型部署及挑战。

**第二部分：机器学习基础概念**

*   **1. 什么是机器学习 (Machine Learning)?**
    *   **定义:**
        *   "The ability to acquire knowledge, by extracting patterns from raw data." (从原始数据中**提取模式**以获取**知识**的能力。 - Goodfellow, Bengio, Courville)
        *   "A set of tools for modeling and understanding complex datasets." (用于**建模**和**理解复杂数据集**的工具。 - James, Witten, Hastie, Tibshirani)
    *   **本质:**  让计算机系统从数据中学习，并根据学习到的知识进行预测或决策。
    *   **与统计学习的关系:**  密切相关，统计学习 (Statistical Learning) 更强调统计学方法在数据分析和模型构建中的应用。
*   **2. 什么是数据 (Data)?**
    *   **数据:** "Data is the materialisation of an observation or a measurement." (对观察或测量的具体化。)
    *   **数据集 (Datasets):** "Datasets are data formatted as collections of items described by a set of pre-defined attributes." (格式化的数据集合，由多个“条目 (items)” 组成，每个条目都由一组预定义的“属性 (attributes)” 描述。)
    *   **常用术语:**
        *   **条目 (Item) / 样本 (Sample) / 实例 (Instance) / 点 (Point):**  数据集中的一行。
        *   **属性 (Attribute) / 特征 (Feature) / 变量 (Variable):**  数据集中的一列。
*   **3. 什么是知识 (Knowledge)?**
    *   **定义:**  对事物、事实、信息的认识和理解。
    *   **表现形式:**
        *   **命题 (Proposition):**  "statement, law" (陈述或定律)。
        *   **叙述 (Narrative):**  "description, story" (描述或故事)。
        *   **模型 (Model):**  "mathematical or computer" (数学或计算机模型)（本课程主要使用模型表示知识）。
*   **4. 作为模型的知识**
    *   **模型:** "Models describe relationships between attributes." (描述属性之间的关系。)
    *   **数学模型与计算机模型的等价性:**
        *   "Mathematical models can be implemented as computer programs." (数学模型可以实现为计算机程序。)
        *   "Every computer model has a corresponding mathematical expression." (每个计算机模型都有一个对应的数学表达式。)
*   **5. 数据科学与科学方法**
    *   **科学的核心:**  "science is about evaluating our knowledge." (评估知识)
    *   **数据的作用:**  "We use data together with accepted knowledge in this evaluation." (与已被接受的知识一起用于评估。)
    *   **科学方法 (Scientific Method):**  系统的获取知识的方法。
    *   **可证伪性 (Falsifiability):**  科学理论的重要特征。
    *   **数据偏差 (Data Bias):** 数据收集、处理或分析过程中的系统性误差。
    *   **方法论 (Methodology):** "A set of tools together with a methodology..." (一套系统的、理论化的研究方法。)
*   **6. 机器学习的视角：部署优先 (问题优先)**
    *   "In CBU5201 we use a deployment-first (problem-first) approach..." (本课程采用“部署优先/问题优先”的方法。)
    *   **部署优先 (Deployment-first):**  以实际应用为导向，先有问题，再获取数据集，最后产生模型。
    *   **机器学习的定义 (本课程):** "A set of tools together with a methodology... for solving scientific, engineering and business problems... using data." (一套工具加上一套方法论，用于解决科学、工程和商业问题，并使用数据。)
*   **7. 人工智能 (AI) 与机器学习 (ML) 的关系**
    *   **人工智能 (Artificial Intelligence, AI):**  "Definitions of AI include creating machines that act like humans, think like humans, act rationally or think rationally." (使计算机能够执行通常需要人类智能才能完成的任务。)
    *   **强人工智能 (Artificial General Intelligence, AGI):**  具有与人类同等或超越人类智能水平的人工智能。
    *   **弱人工智能 (Artificial Narrow Intelligence, ANI):**  专门针对特定任务设计的人工智能。
    *   **关系:**  ML 是 AI 的一个分支，一些 AI 解决方案使用 ML 算法，一些则不使用。ML 也可以在 AI 领域之外使用。
    *   **本课程重点:**  机器学习，而非人工智能。

**第三部分：机器学习的两个阶段**

*   **1. 学习 (Learning) 阶段:**  构建模型。
    *   **输入:**  "Prior knowledge" (先验知识) 和 "Data" (数据)。
    *   **过程:**  "The model is built." (使用数据和质量指标创建模型，也称为“拟合模型”。)
    *   **输出:**  "Model" (模型)。
*   **2. 部署 (Deployment) 阶段:**  使用模型。
    *   **输入:**  "Model" (模型)。
    *   **过程:**  "The model is used." (将训练好的模型应用到实际场景。)
    *   **输出:**  "Prediction, Action, Insight" (预测、行动、洞察)。
*   **示例:**  电子商务中的推荐系统 (eCommerce)。
*   **实践:**  数据科学竞赛 (Data science competitions) (例如 Kaggle)。
*   **基本方法论:**  "Basic machine learning methodologies include two separate tasks:" (包含两个独立任务：)
    *   **训练 (Training):**  "A model is created using data and a quality metric." (使用训练集数据和质量指标创建模型。)
    *   **测试 (Testing):**  "The performance of the model during deployment is assessed using new, unseen data." (使用测试集数据评估模型性能，测试集数据必须独立于训练集。)
*   **关键概念:**
    *   **过拟合 (Overfitting):**  模型在训练集上表现良好，但在测试集上表现差。
    *   **泛化能力 (Generalization Ability):**  模型对新数据的适应能力。

**第四部分：机器学习的分类法**

*   **1. 监督学习 (Supervised Learning):**
    *   **定义:**  "In supervised learning, we are given a new item (rabbit) such that the value of one of its attributes is unknown to us (rabbit's heartbeat)." (从带有标签的数据中学习，目标是预测未知数据的标签。)
    *   **关键概念:**
        *   **预测因子 (Predictor):**  用于预测标签的属性。
        *   **标签 (Label):**  需要预测的属性。
        *   **已标记样本 (Labelled Examples):**  包含预测因子和标签的数据样本。
    *   **类型:**
        *   **分类 (Classification):**  "The label is a discrete variable." (标签是离散变量) (例如：垃圾邮件/非垃圾邮件)。
        *   **回归 (Regression):**  "The label is a continuous variable." (标签是连续变量) (例如：动物心率)。
*   **2. 无监督学习 (Unsupervised Learning):**
    *   **定义:**  "In unsupervised learning, we set out to find the underlying structure of our dataset." (从没有标签的数据中学习，目标是发现数据的内在结构或模式。)
    *   **作用:**  "This can be useful to gain understanding, identify anomalies, compress our data and reduce processing time." (增进理解、识别异常、压缩数据、减少处理 time。)
    *   **应用:**  "Customer segmentation." (客户细分), "Social community detection." (社交群体检测), "Recommendation systems." (推荐系统), "Evolutionary analysis." (进化分析)。
    *   **方法:**
        *   **结构分析 (Structure Analysis):**
            *   **聚类分析 (Cluster analysis):**  "Focuses on groups of data points." (将数据点分成不同的组。)
            *   **成分分析 (Component analysis):**  "Identifies directions of interest." (识别感兴趣的方向) (例如主成分分析 PCA)。
        *   **密度估计 (Density Estimation):**  "Density estimation techniques provide statistical models that describe the distribution of samples in the attribute space." (估计概率密度函数。)

**第五部分：其他重要概念**

*   **外推 (Extrapolation):**  根据已知数据范围之外的数据点进行预测，风险较高。
*   **领域知识 (Domain Knowledge):**  "Know thy domain!" (关于特定领域的知识，在机器学习中非常重要，用于解释数据、构建模型和评估结果。)

**第六部分：课程安排与评估**

*   **课程内容:**  包括导论、回归、分类、方法论、神经网络与深度学习、结构分析、密度估计、模型部署等。
*   **学习安排:**  150 个学习小时，持续 4 个区块周，包括讲座和实验。
*   **评估方式:**
    *   期末考试：70%
    *   平时作业：30% (包括基于实验的小测验和小型项目)

**总结:**

这份学习笔记涵盖了PDF文件中的所有重要知识点，并提供了关键定义的中英对照。从机器学习的基本概念到分类方法，再到课程安排和评估方式，力求全面、清晰、易懂。希望这份笔记能帮助你更好地理解机器学习的基础知识，并在 CBU5201 课程中取得好成绩!