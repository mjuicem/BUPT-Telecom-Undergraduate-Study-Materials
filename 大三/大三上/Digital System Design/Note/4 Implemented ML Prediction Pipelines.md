*   * # 4 Implemented ML Prediction Pipelines
    
      **Overview:**
    
      The **HOLMES** System leverages a combination of automatic speech recognition (ASR) and a specialized language model for deception detection. The pipeline operates as follows:
    
      1. **Transformation Stage:** The input audio recording is transcribed into text using OpenAI's **Whisper** ASR model. This stage converts the audio signal into a textual representation that can be processed by the subsequent stages.
      2. **Model Stage:** The transcribed text is fed into **HOLMES-26M**, a fine-tuned language model based on the transformer architecture. This model processes the text and outputs "True Story" or "Deceptive Story".
      3. **Ensemble Stage:** The predictions from five different **HOLMES-26M** models, each trained on a different fold of the MLEnd dataset during the cross-validated SFT phase, are combined using a majority voting scheme to produce the final prediction.
    
      **Pipeline Input and Output:**
    
      *   **Input:** A 3-5 minute audio recording of a narrated story (in `.wav` or `.mp3` format).
      *   **Output:** A binary prediction (0 for "Deceptive Story", 1 for "True Story") indicating whether the story is classified as deceptive or true, along with a confidence score (probability).
    
      **Pipeline Stages and Intermediate Data Structures:**
    
      | Stage          | Input                                          | Output                                                    | Intermediate Data Structure                                  |
      | :------------- | :--------------------------------------------- | :-------------------------------------------------------- | :----------------------------------------------------------- |
      | Transformation | Audio recording (.wav, .mp3)                   | Transcribed text (string)                                 | Raw audio data (waveform) -> MFCC features ->  Encoded audio features ->  Decoded text (string) |
      | Model          | Transcribed text (string)                      | Probability score (float, between 0 and 1) for each model | Tokenized text (list of integers) ->  Model embeddings -> Hidden states -> Logits -> Final Output |
      | Ensemble       | Probability scores (5 floats, from each model) | Binary prediction (0 or 1)                                | List of 5 probability scores ->  List of 5 binary predictions -> Final prediction |
    
      ## 4.1 Transformation Stage
    
      **Objective:** To convert the input audio recording into a textual representation that can be processed by the subsequent stages of the pipeline.
    
      **Input:** A 3-5 minute audio recording of a narrated story (`.wav` or `.mp3` format).
    
      **Output:** The transcribed text of the narrated story (string).
    
      
    
      This stage utilizes OpenAI's Whisper, a state-of-the-art automatic speech recognition (ASR) model, to transcribe the audio recording into text. The process involves the following steps:
    
      1. **Audio Loading:** The audio recording is loaded from the input file.
      2. **Feature Extraction:** Whisper's internal feature extraction process is applied. This typically involves:
          *   Converting the raw audio waveform into a sequence of Mel-frequency cepstral coefficients (MFCCs)
          *   Encoding these features into a representation that captures the relevant acoustic information.
      3. **Speech Recognition:** Whisper's ASR engine processes the encoded audio features and generates the corresponding text transcript using its trained acoustic and language models. This involves:
          *   Decoding the encoded features to generate a sequence of phonemes or subword units.
          *   Using a language model to convert the phoneme/subword sequence into a coherent text transcript.
      4. **Text Output:** The transcribed text is outputted as a string.
    
      
    
      
    
      **Implementation Details:**
    
      *   The OpenAI's API will be used.
    
      
    
      **Implementation:**
    
      ## 4.2 Model Stage
    
      **Objective:** To process the transcribed text and output a probability score representing the model's confidence in the story's truthfulness.
    
      **Input:** The transcribed text of the narrated story (string).
    
      **Output:** A probability score (float between 0 and 1) for each of the five models, indicating the model's confidence that the story is true.
    
      
    
      This stage utilizes **HOLMES-26M**, a fine-tuned language model based on the transformer architecture, to analyze the transcribed text and predict the likelihood of deception. The process involves the following steps:
    
      1. **Tokenization:** The input text is tokenized using the **HOLMES-26M** tokenizer, which converts the text into a sequence of numerical tokens that can be processed by the model.
      2. **Padding/Truncation:** The tokenized sequence is padded or truncated to a fixed length (`max_seq_len`) to ensure consistent input dimensions.
      3. **Model Forward Pass:** The preprocessed token sequence is fed into the **HOLMES-26M** model. The model processes the input through its layers, including the embedding layer, transformer blocks, and output layer.
      4. **Probability Output:** The output layer produces a logit for each class (Deceptive/True). These logits are then passed through a softmax function to obtain probability scores for each class. The probability score for the "True Story" class (class 1) is extracted.
    
      **Implementation Details:**
    
      *   The **HOLMES-26M** model, as described in Section 3.3, will be used.
      *   Five different instances of **HOLMES-26M**, each loaded with a different checkpoint from the cross-validated SFT phase, will be used.
    
      
    
      **Implementation:**
    
      
    
      ## 4.3 Ensemble Stage
    
      **Objective:** To combine the predictions from the five **HOLMES-26M** models to produce a final prediction and confidence score.
    
      **Input:** Five probability scores (floats between 0 and 1), one from each of the five **HOLMES-26M** models.
    
      **Output:** A binary prediction (0 for "Deceptive Story", 1 for "True Story") and a confidence score (float).
    
      **Process:**
    
      This stage employs a majority voting scheme to aggregate the predictions from the five models. The process involves the following steps:
    
      1. **Convert Probabilities to Predictions:** Each of the five probability scores is converted to a binary prediction using a threshold of 0.5. If the probability score is greater than or equal to 0.5, the prediction is 1 ("True Story"); otherwise, it is 0 ("Deceptive Story").
      2. **Majority Vote:** The final prediction is determined by the majority vote among the five individual predictions. The class that receives the most votes is chosen as the final prediction.
    
      **Implementation Details:**
    
      *   A simple voting mechanism will be implemented to determine the majority prediction.
      *   In case of a tie (e.g., 2 votes for "Deceptive", 2 votes for "True", and 1 abstention), the prediction can be randomly assigned or a more sophisticated tie-breaking mechanism can be implemented.
    
      
    
      **Implementation:**
    
      



