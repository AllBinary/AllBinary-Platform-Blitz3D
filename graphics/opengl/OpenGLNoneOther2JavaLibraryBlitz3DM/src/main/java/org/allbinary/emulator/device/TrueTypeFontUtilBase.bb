; jpackage org.allbinary.emulator.device
; jclass TrueTypeFontUtilBase extends Object
Global TrueTypeFontUtilBase__sinit% = 0
Function TrueTypeFontUtilBase__clinit%()
    If (TrueTypeFontUtilBase__sinit <> 0) Then
        Return 0
    EndIf
    TrueTypeFontUtilBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TrueTypeFontUtilBase__initFields%(this%)
    Return 0
    Return 0
End Function
Function TrueTypeFontUtilBase__init_1%(this%, p_scale%)
    Local l_scale%
    l_scale = p_scale
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrueTypeFontUtilBase__initFields(this)
    Return 0
    Return 0
End Function
Function TrueTypeFontUtilBase__new_1%(p_scale%)
    Local this%
    TrueTypeFontUtilBase__clinit()
    this = jnew(jcid_TrueTypeFontUtilBase, jsize_TrueTypeFontUtilBase)
    TrueTypeFontUtilBase__init_1(this, p_scale)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TrueTypeFontUtilBase__m_getAsTextureSize_1__pI%(this%, p_textureSize%)
    Local l_textureSize%
    l_textureSize = p_textureSize
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function
Function TrueTypeFontUtilBase__m_getCellSize_1__pI%(this%, p_cellSize%)
    Local l_cellSize%
    l_cellSize = p_cellSize
    Return ($FFFFFFFF)
    Return 0
    Return 0
End Function

