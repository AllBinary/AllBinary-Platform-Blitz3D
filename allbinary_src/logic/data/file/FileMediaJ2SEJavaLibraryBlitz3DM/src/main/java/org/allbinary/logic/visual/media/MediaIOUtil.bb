; jpackage org.allbinary.logic.visual.media
; jclass MediaIOUtil extends Object
Global MediaIOUtil__sinit% = 0
Global MediaIOUtil__sv_instance% = 0
Function MediaIOUtil__sget_instance%()
    MediaIOUtil__clinit()
    Return MediaIOUtil__sv_instance
    Return 0
End Function
Function MediaIOUtil__sset_instance%(v%)
    MediaIOUtil__clinit()
    MediaIOUtil__sv_instance = v
    Return v
    Return 0
End Function
Function MediaIOUtil__clinit%()
    If (MediaIOUtil__sinit <> 0) Then
        Return 0
    EndIf
    MediaIOUtil__sinit = 1
    Object__clinit()
    MediaIOUtil__sv_instance = MediaIOUtil__new_0()
    Return 0
    Return 0
End Function
Function MediaIOUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function MediaIOUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MediaIOUtil__initFields(this)
    Return 0
End Function
Function MediaIOUtil__new_0%()
    Local this%
    MediaIOUtil__clinit()
    this = jnew(jcid_MediaIOUtil, jsize_MediaIOUtil)
    MediaIOUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MediaIOUtil__s_getInstance_0%()
    MediaIOUtil__clinit()
    Return MediaIOUtil__sget_instance()
    Return 0
    Return 0
End Function
Function MediaIOUtil__m_getReaderFormatNames_0%(this%)
    Return ImageIO__s_getReaderFormatNames_0()
    Return 0
    Return 0
End Function
Function MediaIOUtil__m_getWriterFormatNames_0%(this%)
    Return ImageIO__s_getWriterFormatNames_0()
    Return 0
    Return 0
End Function

