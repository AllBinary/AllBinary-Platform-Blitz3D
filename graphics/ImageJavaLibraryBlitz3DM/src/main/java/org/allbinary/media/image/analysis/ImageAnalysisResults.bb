; jpackage org.allbinary.media.image.analysis
; jclass ImageAnalysisResults extends Object
; jfield ImageAnalysisResults imageColorRangeResults imageColorResults averageAmbientLevel
Global ImageAnalysisResults__sinit% = 0
Function ImageAnalysisResults__clinit%()
    If (ImageAnalysisResults__sinit <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResults__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageAnalysisResults__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageAnalysisResults__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResults__initFields(this)
    ImageAnalysisResults__uset_imageColorRangeResults(this, ImageColorRangeResults__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageAnalysisResults__uset_imageColorResults(this, ImageColorResults__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageAnalysisResults__new_0%()
    Local this%
    ImageAnalysisResults__clinit()
    this = jnew(jcid_ImageAnalysisResults, jsize_ImageAnalysisResults)
    ImageAnalysisResults__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageAnalysisResults__m_getImageColorRangeResults_0%(this%)
    Return ImageAnalysisResults__uget_imageColorRangeResults(this)
    Return 0
    Return 0
End Function
Function ImageAnalysisResults__m_setImageColorRangeResults_1__pO%(this%, p_imageColorRangeResults%)
    Local l_imageColorRangeResults%
    l_imageColorRangeResults = p_imageColorRangeResults
    ImageAnalysisResults__uset_imageColorRangeResults(this, l_imageColorRangeResults)
    Return 0
    Return 0
End Function
Function ImageAnalysisResults__m_getAverageAmbientLevel_0%(this%)
    Return ImageAnalysisResults__uget_averageAmbientLevel(this)
    Return 0
    Return 0
End Function
Function ImageAnalysisResults__m_setAverageAmbientLevel_1__pD%(this%, p_averageAmbientLevel%)
    Local l_averageAmbientLevel%
    l_averageAmbientLevel = p_averageAmbientLevel
    ImageAnalysisResults__uset_averageAmbientLevel(this, l_averageAmbientLevel)
    Return 0
    Return 0
End Function
Function ImageAnalysisResults__m_getImageColorResults_0%(this%)
    Return ImageAnalysisResults__uget_imageColorResults(this)
    Return 0
    Return 0
End Function
Function ImageAnalysisResults__m_setImageColorResults_1__pO%(this%, p_imageColorResults%)
    Local l_imageColorResults%
    l_imageColorResults = p_imageColorResults
    ImageAnalysisResults__uset_imageColorResults(this, l_imageColorResults)
    Return 0
    Return 0
End Function

