; jpackage org.allbinary.thread
; jclass BaseImageLoadingProcessor extends Object
Global BaseImageLoadingProcessor__sinit% = 0
Global BaseImageLoadingProcessor__sv_instance% = 0
Function BaseImageLoadingProcessor__sget_instance%()
    BaseImageLoadingProcessor__clinit()
    Return BaseImageLoadingProcessor__sv_instance
    Return 0
End Function
Function BaseImageLoadingProcessor__sset_instance%(v%)
    BaseImageLoadingProcessor__clinit()
    BaseImageLoadingProcessor__sv_instance = v
    Return v
    Return 0
End Function
Function BaseImageLoadingProcessor__clinit%()
    If (BaseImageLoadingProcessor__sinit <> 0) Then
        Return 0
    EndIf
    BaseImageLoadingProcessor__sinit = 1
    Object__clinit()
    BaseImageLoadingProcessor__sv_instance = BaseImageLoadingProcessor__new_0()
    Return 0
    Return 0
End Function
Function BaseImageLoadingProcessor__initFields%(this%)
    Return 0
    Return 0
End Function
Function BaseImageLoadingProcessor__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseImageLoadingProcessor__initFields(this)
    Return 0
End Function
Function BaseImageLoadingProcessor__new_0%()
    Local this%
    BaseImageLoadingProcessor__clinit()
    this = jnew(jcid_BaseImageLoadingProcessor, jsize_BaseImageLoadingProcessor)
    BaseImageLoadingProcessor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseImageLoadingProcessor__s_getInstance_0%()
    BaseImageLoadingProcessor__clinit()
    Return BaseImageLoadingProcessor__sget_instance()
    Return 0
    Return 0
End Function
Function BaseImageLoadingProcessor__m_runTask_0%(this%)
    Return 0
    Return 0
End Function

