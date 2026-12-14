; jpackage org.allbinary.image
; jclass ChoiceGroupImageUtil extends Object
Global ChoiceGroupImageUtil__sinit% = 0
Global ChoiceGroupImageUtil__sv_instance% = 0
Function ChoiceGroupImageUtil__sget_instance%()
    ChoiceGroupImageUtil__clinit()
    Return ChoiceGroupImageUtil__sv_instance
    Return 0
End Function
Function ChoiceGroupImageUtil__sset_instance%(v%)
    ChoiceGroupImageUtil__clinit()
    ChoiceGroupImageUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ChoiceGroupImageUtil__clinit%()
    If (ChoiceGroupImageUtil__sinit <> 0) Then
        Return 0
    EndIf
    ChoiceGroupImageUtil__sinit = 1
    Object__clinit()
    ChoiceGroupImageUtil__sv_instance = ChoiceGroupImageUtil__new_0()
    Return 0
    Return 0
End Function
Function ChoiceGroupImageUtil__initFields%(this%)
    Return 0
    Return 0
End Function
Function ChoiceGroupImageUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ChoiceGroupImageUtil__initFields(this)
    Return 0
End Function
Function ChoiceGroupImageUtil__new_0%()
    Local this%
    ChoiceGroupImageUtil__clinit()
    this = jnew(jcid_ChoiceGroupImageUtil, jsize_ChoiceGroupImageUtil)
    ChoiceGroupImageUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ChoiceGroupImageUtil__s_getInstance_0%()
    ChoiceGroupImageUtil__clinit()
    Return ChoiceGroupImageUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ChoiceGroupImageUtil__m_init_0%(this%)
    Local l_features%, l_choiceGroupFactory%, l_imageArray%, l_preResourceImageUtil%, l_size%
    Local l_index%, jfirst_N71903%
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_choiceGroupFactory = ChoiceGroupImageFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageArray = jm_getImageArray_0(l_choiceGroupFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) <> 0) Then
        l_preResourceImageUtil = PreResourceImageUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_size = jr_alen(l_imageArray)
        l_index = 0
        jfirst_N71903 = 1
        Repeat
            If (Not jfirst_N71903) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71903 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jr_aset(l_imageArray, l_index, jm_encapsulate_1__hO(l_preResourceImageUtil, jr_aget(l_imageArray, l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_init_1__hA(l_choiceGroupFactory, l_imageArray)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ChoiceGroupImageUtil__m_update_1__pO__xGL%(this%, p_gl%)
    Local l_gl%, l_features%, l_choiceGroupFactory%, l_imageArray%, l_preResourceImageUtil%
    Local l_size%, l_index%, jfirst_N72406%
    l_gl = p_gl
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_choiceGroupFactory = ChoiceGroupImageFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageArray = jm_getImageArray_0(l_choiceGroupFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) <> 0) Then
        l_preResourceImageUtil = PreResourceImageUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_size = jr_alen(l_imageArray)
        l_index = 0
        jfirst_N72406 = 1
        Repeat
            If (Not jfirst_N72406) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N72406 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jm_updateGL_2__hOO(l_preResourceImageUtil, l_gl, jr_aget(l_imageArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_init_1__hA(l_choiceGroupFactory, l_imageArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ChoiceGroupImageUtil__m_update_1__pO__xGraphics%(this%, p_graphics%)
    Local l_graphics%, l_features%, l_choiceGroupFactory%, l_imageArray%, l_preResourceImageUtil%
    Local l_size%, l_index%, jfirst_N72912%
    l_graphics = p_graphics
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_choiceGroupFactory = ChoiceGroupImageFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_imageArray = jm_getImageArray_0(l_choiceGroupFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isDefault_1__hU(l_features, jgetf_OPENGL(OpenGLFeatureFactory__s_getInstance_0())) <> 0) Then
        l_preResourceImageUtil = PreResourceImageUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_size = jr_alen(l_imageArray)
        l_index = 0
        jfirst_N72912 = 1
        Repeat
            If (Not jfirst_N72912) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N72912 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jm_update_2__hOO(l_preResourceImageUtil, l_graphics, jr_aget(l_imageArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jm_init_1__hA(l_choiceGroupFactory, l_imageArray)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

