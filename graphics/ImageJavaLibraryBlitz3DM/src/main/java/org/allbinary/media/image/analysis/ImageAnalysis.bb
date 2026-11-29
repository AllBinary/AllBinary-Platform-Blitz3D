; jpackage org.allbinary.media.image.analysis
; jclass ImageAnalysis extends Object
; jfield ImageAnalysis logUtil
Global ImageAnalysis__sinit% = 0
Global ImageAnalysis__sv_instance% = 0
Function ImageAnalysis__sget_instance%()
    ImageAnalysis__clinit()
    Return ImageAnalysis__sv_instance
    Return 0
End Function
Function ImageAnalysis__sset_instance%(v%)
    ImageAnalysis__clinit()
    ImageAnalysis__sv_instance = v
    Return v
    Return 0
End Function
Function ImageAnalysis__clinit%()
    If (ImageAnalysis__sinit <> 0) Then
        Return 0
    EndIf
    ImageAnalysis__sinit = 1
    Object__clinit()
    ImageAnalysis__sv_instance = ImageAnalysis__new_0()
    Return 0
    Return 0
End Function
Function ImageAnalysis__initFields%(this%)
    ImageAnalysis__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageAnalysis__s_getInstance_0%()
    ImageAnalysis__clinit()
    Return ImageAnalysis__sget_instance()
    Return 0
    Return 0
End Function
Function ImageAnalysis__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysis__initFields(this)
    Return 0
    Return 0
End Function
Function ImageAnalysis__new_0%()
    Local this%
    ImageAnalysis__clinit()
    this = jnew(jcid_ImageAnalysis, jsize_ImageAnalysis)
    ImageAnalysis__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageAnalysis__m_process_2__pAO%(this%, p_bufferedImageArray%, p_colorRangeInterface%)
    Local l_bufferedImageArray%, l_colorRangeInterface%, l_commonStrings%, l_imageAnalysisResultsArray%
    Local l_index%, jfirst_N69377%
    l_bufferedImageArray = p_bufferedImageArray
    l_colorRangeInterface = p_colorRangeInterface
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ImageAnalysis__uget_logUtil(this), jr_concat(jgetf_START(CommonLabels__s_getInstance_0()), jm_toString_0(l_colorRangeInterface)), this, jgetf_PROCESS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageAnalysisResultsArray = jr_newArray(jr_alen(l_bufferedImageArray))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69377 = 1
    Repeat
        If (Not jfirst_N69377) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69377 = 0
        If (Not (l_index < jr_alen(l_bufferedImageArray))) Then
            Exit
        EndIf
        jr_aset(l_imageAnalysisResultsArray, l_index, ImageAnalysis__s_process_2__hOO(jr_aget(l_bufferedImageArray, l_index), l_colorRangeInterface))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_imageAnalysisResultsArray
    Return 0
    Return 0
End Function
Function ImageAnalysis__s_process_2__pOO%(p_bufferedImage%, p_colorRangeInterface%)
    Local l_bufferedImage%, l_colorRangeInterface%, l_imageAnalysisResults%, l_redTotal%, l_greenTotal%
    Local l_blueTotal%, l_indexY%, jfirst_N69755%, l_indexX%, jfirst_N69763%, l_keyInteger%
    Local l_colorCacheable%, l_color%, l_totalPixels%, l_colorAverage%
    ImageAnalysis__clinit()
    l_bufferedImage = p_bufferedImage
    l_colorRangeInterface = p_colorRangeInterface
    l_imageAnalysisResults = ImageAnalysisResults__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_redTotal = 0
    l_greenTotal = 0
    l_blueTotal = 0
    l_indexY = 0
    jfirst_N69755 = 1
    Repeat
        If (Not jfirst_N69755) Then
            l_indexY = (l_indexY + 1)
        EndIf
        jfirst_N69755 = 0
        If (Not (l_indexY < jm_getHeight_0(l_bufferedImage))) Then
            Exit
        EndIf
        l_indexX = 0
        jfirst_N69763 = 1
        Repeat
            If (Not jfirst_N69763) Then
                l_indexX = (l_indexX + 1)
            EndIf
            jfirst_N69763 = 0
            If (Not (l_indexX < jm_getWidth_0(l_bufferedImage))) Then
                Exit
            EndIf
            l_keyInteger = Integer__s_valueOf_1__hU(jm_getRGB_2__hII(l_bufferedImage, l_indexX, l_indexY))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_colorCacheable = jm_get_1__hO(ColorCacheFactory__s_getInstance_0(), l_keyInteger)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_color = jm_getColor_0(l_colorCacheable)
            If (jexc <> 0) Then
                Exit
            EndIf
            ImageAnalysis__s_processColorRangeResults_3__hOOO(l_imageAnalysisResults, l_colorRangeInterface, l_color)
            If (jexc <> 0) Then
                Exit
            EndIf
            ImageAnalysis__s_processImageColorResults_3__hUOO(jm_getImageColorResults_0(l_imageAnalysisResults), l_colorRangeInterface, l_color)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_redTotal = (l_redTotal + jm_getRed_0(l_color))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_greenTotal = (l_greenTotal + jm_getGreen_0(l_color))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_blueTotal = (l_blueTotal + jm_getBlue_0(l_color))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalPixels = jm_getTotalPixelsChecked_0(jm_getImageColorRangeResults_0(l_imageAnalysisResults))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_colorAverage = jm_getColorAverage_0(jm_getImageColorResults_0(l_imageAnalysisResults))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAvgRed_1__hD(l_colorAverage, jd((jf(jl2d(l_redTotal)) / jf(jl2d(l_totalPixels)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAvgGreen_1__hD(l_colorAverage, jd((jf(jl2d(l_greenTotal)) / jf(jl2d(l_totalPixels)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAvgBlue_1__hD(l_colorAverage, jd((jf(jl2d(l_blueTotal)) / jf(jl2d(l_totalPixels)))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_imageAnalysisResults
    Return 0
    Return 0
End Function
Function ImageAnalysis__s_processColorRangeResults_3__pOOO%(p_imageAnalysisResults%, p_colorRangeInterface%, p_color%)
    Local l_imageAnalysisResults%, l_colorRangeInterface%, l_color%
    ImageAnalysis__clinit()
    l_imageAnalysisResults = p_imageAnalysisResults
    l_colorRangeInterface = p_colorRangeInterface
    l_color = p_color
    If (jm_isInRange_1__hO(l_colorRangeInterface, l_color) <> 0) Then
        jm_addMatchingPixelsChecked_0(jm_getImageColorRangeResults_0(l_imageAnalysisResults))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
    EndIf
    jm_addTotalPixelsChecked_0(jm_getImageColorRangeResults_0(l_imageAnalysisResults))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageAnalysis__s_processImageColorResults_3__pOOO%(p_imageColorResults%, p_colorRangeInterface%, p_color%)
    Local l_imageColorResults%, l_colorRangeInterface%, l_color%
    ImageAnalysis__clinit()
    l_imageColorResults = p_imageColorResults
    l_colorRangeInterface = p_colorRangeInterface
    l_color = p_color
    If (jm_getRed_0(l_color) < jm_getMinRed_0(jm_getColorRange_0(l_imageColorResults))) Then
        jm_setMinRed_1__hI(jm_getColorRange_0(l_imageColorResults), jm_getRed_0(l_color))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getGreen_0(l_color) < jm_getMinGreen_0(jm_getColorRange_0(l_imageColorResults))) Then
        jm_setMinGreen_1__hI(jm_getColorRange_0(l_imageColorResults), jm_getGreen_0(l_color))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getBlue_0(l_color) < jm_getMinBlue_0(jm_getColorRange_0(l_imageColorResults))) Then
        jm_setMinBlue_1__hI(jm_getColorRange_0(l_imageColorResults), jm_getBlue_0(l_color))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getRed_0(l_color) > jm_getMaxRed_0(jm_getColorRange_0(l_imageColorResults))) Then
        jm_setMaxRed_1__hI(jm_getColorRange_0(l_imageColorResults), jm_getRed_0(l_color))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getGreen_0(l_color) > jm_getMaxGreen_0(jm_getColorRange_0(l_imageColorResults))) Then
        jm_setMaxGreen_1__hI(jm_getColorRange_0(l_imageColorResults), jm_getGreen_0(l_color))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jm_getBlue_0(l_color) > jm_getMaxBlue_0(jm_getColorRange_0(l_imageColorResults))) Then
        jm_setMaxBlue_1__hI(jm_getColorRange_0(l_imageColorResults), jm_getBlue_0(l_color))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

