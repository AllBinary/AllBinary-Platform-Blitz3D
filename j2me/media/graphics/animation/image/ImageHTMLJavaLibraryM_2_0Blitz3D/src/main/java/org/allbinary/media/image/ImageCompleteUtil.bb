; jpackage org.allbinary.media.image
; jclass ImageCompleteUtil extends Object
; jfield ImageCompleteUtil ISREADY COMPLETE
Global ImageCompleteUtil__sinit% = 0
Global ImageCompleteUtil__sv_instance% = 0
Function ImageCompleteUtil__sget_instance%()
    ImageCompleteUtil__clinit()
    Return ImageCompleteUtil__sv_instance
    Return 0
End Function
Function ImageCompleteUtil__sset_instance%(v%)
    ImageCompleteUtil__clinit()
    ImageCompleteUtil__sv_instance = v
    Return v
    Return 0
End Function
Function ImageCompleteUtil__clinit%()
    If (ImageCompleteUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageCompleteUtil__sinit = 1
    Object__clinit()
    ImageCompleteUtil__sv_instance = ImageCompleteUtil__new_0()
    Return 0
    Return 0
End Function
Function ImageCompleteUtil__initFields%(this%)
    ImageCompleteUtil__uset_ISREADY(this, jr_str(jls_9d44bee4fccc00cf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCompleteUtil__uset_COMPLETE(this, jr_str(jls_382e31e5737720b9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCompleteUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ImageCompleteUtil__initFields(this)
    Return 0
End Function
Function ImageCompleteUtil__new_0%()
    Local this%
    ImageCompleteUtil__clinit()
    this = jnew(jcid_ImageCompleteUtil, jsize_ImageCompleteUtil)
    ImageCompleteUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCompleteUtil__s_getInstance_0%()
    ImageCompleteUtil__clinit()
    Return ImageCompleteUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ImageCompleteUtil__m_waitForImage_2__pOS%(this%, p_image%, p_name%)
    Local l_image%, l_name%
    l_image = p_image
    l_name = p_name
    Return 0
    Return 0
End Function
Function ImageCompleteUtil__m_isReady_3__pOSO%(this%, p_image%, p_name%, p_timeDelayHelper%)
    Local l_image%, l_name%, l_timeDelayHelper%, l_playnImage%, l_playnCoreImage%, jt_0%, l_commonStrings%
    l_image = p_image
    l_name = p_name
    l_timeDelayHelper = p_timeDelayHelper
    l_playnImage = l_image
    l_playnCoreImage = jm_getImage_0(l_playnImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isReady_0(l_playnCoreImage) = 0)
    If Not jt_0 Then
        jt_0 = ((jm_width_0(l_playnCoreImage) + jm_height_0(l_playnCoreImage)) <= 0)
    EndIf
    If jt_0 Then
        jm_handleTimeout_1__hS(this, l_name)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jm_isReady_0(l_image) = 0) Then
        jm_init_1__hU(l_image, jm_getImage_0(l_image))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isReady_0(l_image) = 0) Then
            PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_bc624936e9ed731a), jm_getName_0(l_image)), this, ImageCompleteUtil__uget_ISREADY(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreLogUtil__s_put_3__hSOS(jr_concat(ImageCompleteUtil__uget_COMPLETE(this), jm_getName_0(l_image)), this, jgetf_SUCCESS(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function ImageCompleteUtil__m_handleTimeout_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Return 0
    Return 0
End Function
Function ImageCompleteUtil__m_waitForAll_0%(this%)
    Return 0
    Return 0
End Function
; jstr jls_382e31e5737720b9 "Image loading complete for: "
; jstr jls_9d44bee4fccc00cf "isReady"
; jstr jls_bc624936e9ed731a "Waiting for Not Ready Image: "

