; jpackage org.allbinary.graphics.font
; jclass FontDebugBase extends Object
; jfield FontDebugBase SET_FONT
Global FontDebugBase__sinit% = 0
Global FontDebugBase__sv_instanceBase% = 0
Function FontDebugBase__sget_instanceBase%()
    FontDebugBase__clinit()
    Return FontDebugBase__sv_instanceBase
    Return 0
End Function
Function FontDebugBase__sset_instanceBase%(v%)
    FontDebugBase__clinit()
    FontDebugBase__sv_instanceBase = v
    Return v
    Return 0
End Function
Function FontDebugBase__clinit%()
    If (FontDebugBase__sinit <> 0) Then
        Return 0
    EndIf
    FontDebugBase__sinit = 1
    Object__clinit()
    FontDebugBase__sv_instanceBase = FontDebugBase__new_0()
    Return 0
    Return 0
End Function
Function FontDebugBase__initFields%(this%)
    FontDebugBase__uset_SET_FONT(this, jr_str(jls_ac4ad4bfafd93ff5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FontDebugBase__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FontDebugBase__initFields(this)
    Return 0
End Function
Function FontDebugBase__new_0%()
    Local this%
    FontDebugBase__clinit()
    this = jnew(jcid_FontDebugBase, jsize_FontDebugBase)
    FontDebugBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FontDebugBase__s_getInstance_0%()
    FontDebugBase__clinit()
    Return FontDebugBase__sget_instanceBase()
    Return 0
    Return 0
End Function
Function FontDebugBase__m_debugMetrics_4__pODOO%(this%, p_currentFont%, p_convertedTextSize%, p_displayMetrics%, p_stringBuffer%)
    Local l_currentFont%, l_convertedTextSize%, l_displayMetrics%, l_stringBuffer%
    l_currentFont = p_currentFont
    l_convertedTextSize = p_convertedTextSize
    l_displayMetrics = p_displayMetrics
    l_stringBuffer = p_stringBuffer
    Return 0
    Return 0
End Function
Function FontDebugBase__m_debugDpi_2__pIO%(this%, p_densityDpi%, p_stringBuffer%)
    Local l_densityDpi%, l_stringBuffer%
    l_densityDpi = p_densityDpi
    l_stringBuffer = p_stringBuffer
    Return 0
    Return 0
End Function
Function FontDebugBase__m_debugDimension_4__pODIO%(this%, p_currentFont%, p_convertedTextSize%, p_longestDimensionTotalPixels%, p_stringBuffer%)
    Local l_currentFont%, l_convertedTextSize%, l_longestDimensionTotalPixels%, l_stringBuffer%
    l_currentFont = p_currentFont
    l_convertedTextSize = p_convertedTextSize
    l_longestDimensionTotalPixels = p_longestDimensionTotalPixels
    l_stringBuffer = p_stringBuffer
    Return 0
    Return 0
End Function
; jstr jls_ac4ad4bfafd93ff5 "setFont"

