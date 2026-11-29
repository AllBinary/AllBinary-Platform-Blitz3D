; jpackage org.allbinary.media.image.analysis
; jclass ImageColorRangeResults extends Object
; jfield ImageColorRangeResults colorRangeInterface matchingPixelsChecked totalPixelsChecked
Global ImageColorRangeResults__sinit% = 0
Function ImageColorRangeResults__clinit%()
    If (ImageColorRangeResults__sinit <> 0) Then
        Return 0
    EndIf
    ImageColorRangeResults__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageColorRangeResults__initFields%(this%)
    Return 0
    Return 0
End Function
Function ImageColorRangeResults__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageColorRangeResults__initFields(this)
    jm_setColorRangeInterface_1__hO(this, ColorRange__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageColorRangeResults__new_0%()
    Local this%
    ImageColorRangeResults__clinit()
    this = jnew(jcid_ImageColorRangeResults, jsize_ImageColorRangeResults)
    ImageColorRangeResults__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageColorRangeResults__m_getColorRangeInterface_0%(this%)
    Return ImageColorRangeResults__uget_colorRangeInterface(this)
    Return 0
    Return 0
End Function
Function ImageColorRangeResults__m_setColorRangeInterface_1__pO%(this%, p_colorRangeInterface%)
    Local l_colorRangeInterface%
    l_colorRangeInterface = p_colorRangeInterface
    ImageColorRangeResults__uset_colorRangeInterface(this, l_colorRangeInterface)
    Return 0
    Return 0
End Function
Function ImageColorRangeResults__m_getMatchingPixelsChecked_0%(this%)
    Return ImageColorRangeResults__uget_matchingPixelsChecked(this)
    Return 0
    Return 0
End Function
Function ImageColorRangeResults__m_setMatchingPixelsChecked_1__pL%(this%, p_matchingPixelsChecked%)
    Local l_matchingPixelsChecked%
    l_matchingPixelsChecked = p_matchingPixelsChecked
    ImageColorRangeResults__uset_matchingPixelsChecked(this, l_matchingPixelsChecked)
    Return 0
    Return 0
End Function
Function ImageColorRangeResults__m_addMatchingPixelsChecked_0%(this%)
    ImageColorRangeResults__uset_matchingPixelsChecked(this, (ImageColorRangeResults__uget_matchingPixelsChecked(this) + 1))
    Return 0
    Return 0
End Function
Function ImageColorRangeResults__m_getTotalPixelsChecked_0%(this%)
    Return ImageColorRangeResults__uget_totalPixelsChecked(this)
    Return 0
    Return 0
End Function
Function ImageColorRangeResults__m_addTotalPixelsChecked_0%(this%)
    ImageColorRangeResults__uset_totalPixelsChecked(this, (ImageColorRangeResults__uget_totalPixelsChecked(this) + 1))
    Return 0
    Return 0
End Function
Function ImageColorRangeResults__m_setTotalPixelsChecked_1__pL%(this%, p_totalPixelsChecked%)
    Local l_totalPixelsChecked%
    l_totalPixelsChecked = p_totalPixelsChecked
    ImageColorRangeResults__uset_totalPixelsChecked(this, l_totalPixelsChecked)
    Return 0
    Return 0
End Function
Function ImageColorRangeResults__m_getPercent_0%(this%)
    Return (jd((jf(jl2d(jm_getMatchingPixelsChecked_0(this))) / jf(jl2d(jm_getTotalPixelsChecked_0(this))))))
    Return 0
    Return 0
End Function

