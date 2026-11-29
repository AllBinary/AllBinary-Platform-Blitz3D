; jpackage org.allbinary.media.image.analysis
; jclass ImageColorResults extends Object
; jfield ImageColorResults colorRange colorAverage
Global ImageColorResults__sinit% = 0
Function ImageColorResults__clinit%()
    If (ImageColorResults__sinit <> 0) Then
        Return 0
    EndIf
    ImageColorResults__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageColorResults__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageColorResults__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageColorResults__initFields(this)
    jm_setColorRange_1__hO(this, ColorRange__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxRed_1__hI(jm_getColorRange_0(this), ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxGreen_1__hI(jm_getColorRange_0(this), ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMaxBlue_1__hI(jm_getColorRange_0(this), ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinRed_1__hI(jm_getColorRange_0(this), 256)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinGreen_1__hI(jm_getColorRange_0(this), 256)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setMinBlue_1__hI(jm_getColorRange_0(this), 256)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setColorAverage_1__hO(this, ColorAverage__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageColorResults__new_0%()
    Local this%
    ImageColorResults__clinit()
    this = jnew(jcid_ImageColorResults, jsize_ImageColorResults)
    ImageColorResults__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageColorResults__m_getColorRange_0%(this%)
    Return ImageColorResults__uget_colorRange(this)
    Return 0
    Return 0
End Function
Function ImageColorResults__m_setColorRange_1__pO%(this%, p_colorRange%)
    Local l_colorRange%
    l_colorRange = p_colorRange
    ImageColorResults__uset_colorRange(this, l_colorRange)
    Return 0
    Return 0
End Function
Function ImageColorResults__m_getColorAverage_0%(this%)
    Return ImageColorResults__uget_colorAverage(this)
    Return 0
    Return 0
End Function
Function ImageColorResults__m_setColorAverage_1__pO%(this%, p_colorAverage%)
    Local l_colorAverage%
    l_colorAverage = p_colorAverage
    ImageColorResults__uset_colorAverage(this, l_colorAverage)
    Return 0
    Return 0
End Function

