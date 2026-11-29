; jpackage org.allbinary.image
; jclass ImageTypeUtil extends Object
; jfield ImageTypeUtil PNG JPG GIF list
Global ImageTypeUtil__sinit% = 0
Global ImageTypeUtil__sv_SINGLETON% = 0
Function ImageTypeUtil__sget_SINGLETON%()
    ImageTypeUtil__clinit()
    Return ImageTypeUtil__sv_SINGLETON
    Return 0
End Function
Function ImageTypeUtil__sset_SINGLETON%(v%)
    ImageTypeUtil__clinit()
    ImageTypeUtil__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function ImageTypeUtil__clinit%()
    If (ImageTypeUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageTypeUtil__sinit = 1
    Object__clinit()
    ImageTypeUtil__sv_SINGLETON = ImageTypeUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageTypeUtil__initFields%(this%)
    ImageTypeUtil__uset_PNG(this, jr_str(jls_bff139fa05ac583f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageTypeUtil__uset_JPG(this, jr_str(jls_c36bbd258b7ee694))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageTypeUtil__uset_GIF(this, jr_str(jls_d38252762d3d4fd2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageTypeUtil__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageTypeUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageTypeUtil__initFields(this)
    jm_add_1__hS(ImageTypeUtil__uget_list(this), ImageTypeUtil__uget_JPG(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(ImageTypeUtil__uget_list(this), ImageTypeUtil__uget_GIF(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(ImageTypeUtil__uget_list(this), ImageTypeUtil__uget_PNG(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageTypeUtil__new_0%()
    Local this%
    ImageTypeUtil__clinit()
    this = jnew(jcid_ImageTypeUtil, jsize_ImageTypeUtil)
    ImageTypeUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageTypeUtil__m_isSupported_1__pS%(this%, p_mediaFileType%)
    Local l_mediaFileType%, l_index%, jfirst_N66647%, l_name%
    l_mediaFileType = p_mediaFileType
    l_mediaFileType = jm_toLowerCase_0(l_mediaFileType)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jm_size_0(ImageTypeUtil__uget_list(this)) - 1)
    jfirst_N66647 = 1
    Repeat
        If (Not jfirst_N66647) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N66647 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_name = jr_aget(jgetf_objectArray(ImageTypeUtil__uget_list(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(l_mediaFileType, l_name) = 0) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function ImageTypeUtil__s_getInstance_0%()
    ImageTypeUtil__clinit()
    Return ImageTypeUtil__sget_SINGLETON()
    Return 0
    Return 0
End Function
; jstr jls_bff139fa05ac583f "png"
; jstr jls_c36bbd258b7ee694 "jpg"
; jstr jls_d38252762d3d4fd2 "gif"

