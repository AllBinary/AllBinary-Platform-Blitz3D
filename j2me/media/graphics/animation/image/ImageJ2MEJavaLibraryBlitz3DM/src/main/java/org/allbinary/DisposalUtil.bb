; jpackage org.allbinary
; jclass DisposalUtil extends Object
Global DisposalUtil__sinit% = 0
Global DisposalUtil__sv_instance% = 0
Function DisposalUtil__sget_instance%()
    DisposalUtil__clinit()
    Return DisposalUtil__sv_instance
    Return 0
End Function
Function DisposalUtil__sset_instance%(v%)
    DisposalUtil__clinit()
    DisposalUtil__sv_instance = v
    Return v
    Return 0
End Function
Function DisposalUtil__clinit%()
    If (DisposalUtil__sinit <> 0) Then
        Return 0
    EndIf
    DisposalUtil__sinit = 1
    Object__clinit()
    DisposalUtil__sv_instance = DisposalUtil__new_0()
    Return 0
    Return 0
End Function
Function DisposalUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function DisposalUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return DisposalUtil__initFields(this)
    Return 0
End Function
Function DisposalUtil__new_0%()
    Local this%
    DisposalUtil__clinit()
    this = jnew(jcid_DisposalUtil, jsize_DisposalUtil)
    DisposalUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DisposalUtil__s_getInstance_0%()
    DisposalUtil__clinit()
    Return DisposalUtil__sget_instance()
    Return 0
    Return 0
End Function
Function DisposalUtil__m_disposeImage_1__pO%(this%, p_image%)
    Local l_image%
    l_image = p_image
    Return 0
    Return 0
End Function
Function DisposalUtil__m_disposeResource_1__pO%(this%, p_resource%)
    Local l_resource%
    l_resource = p_resource
    If (jm_isDisposed_0(l_resource) = 0) Then
        jm_dispose_0(l_resource)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function

