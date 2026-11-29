; jpackage org.allbinary.emulator.device
; jclass TrueTypeFontUtil extends TrueTypeFontUtilBase
; jfield TrueTypeFontUtil fontImage
Global TrueTypeFontUtil__sinit% = 0
Global TrueTypeFontUtil__sv_instance% = 0
Function TrueTypeFontUtil__sget_instance%()
    TrueTypeFontUtil__clinit()
    Return TrueTypeFontUtil__sv_instance
    Return 0
End Function
Function TrueTypeFontUtil__sset_instance%(v%)
    TrueTypeFontUtil__clinit()
    TrueTypeFontUtil__sv_instance = v
    Return v
    Return 0
End Function
Function TrueTypeFontUtil__clinit%()
    If (TrueTypeFontUtil__sinit <> 0) Then
        Return 0
    EndIf
    TrueTypeFontUtil__sinit = 1
    TrueTypeFontUtilBase__clinit()
    TrueTypeFontUtil__sv_instance = TrueTypeFontUtil__new_0()
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__initFields%(this%)
    TrueTypeFontUtil__uset_fontImage(this, OpenGLESImage__sget_NULL_OPENGL_IMAGE())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__s_getInstance_0%()
    TrueTypeFontUtil__clinit()
    Return TrueTypeFontUtil__sget_instance()
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__init_0%(this%)
    TrueTypeFontUtilBase__init_1(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TrueTypeFontUtil__initFields(this)
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__new_0%()
    Local this%
    TrueTypeFontUtil__clinit()
    this = jnew(jcid_TrueTypeFontUtil, jsize_TrueTypeFontUtil)
    TrueTypeFontUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TrueTypeFontUtil__m_getAsTextureSize_1__pI%(this%, p_textureSize%)
    Local l_textureSize%
    l_textureSize = p_textureSize
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__m_getCellSize_1__pI%(this%, p_cellSize%)
    Local l_cellSize%
    l_cellSize = p_cellSize
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__m_getFontBitmap_4__pSIIO%(this%, p_filename%, p_fontSize%, p_cellSize%, p_basicColor%)
    Local l_filename%, l_fontSize%, l_cellSize%, l_basicColor%
    l_filename = p_filename
    l_fontSize = p_fontSize
    l_cellSize = p_cellSize
    l_basicColor = p_basicColor
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__m_saveFontAtlasAsFile_0%(this%)
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__m_getFontBitmapGL_4__pOSIO%(this%, p_gl%, p_filename%, p_cellSize%, p_basicColor%)
    Local l_gl%, l_filename%, l_cellSize%, l_basicColor%
    l_gl = p_gl
    l_filename = p_filename
    l_cellSize = p_cellSize
    l_basicColor = p_basicColor
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TrueTypeFontUtil__m_getFontWidths_2__pSI%(this%, p_filename%, p_fontSize%)
    Local l_filename%, l_fontSize%
    l_filename = p_filename
    l_fontSize = p_fontSize
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

