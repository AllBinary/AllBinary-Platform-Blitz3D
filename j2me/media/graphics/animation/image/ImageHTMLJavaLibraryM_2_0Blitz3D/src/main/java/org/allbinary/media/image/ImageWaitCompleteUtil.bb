; jpackage org.allbinary.media.image
; jclass ImageWaitCompleteUtil extends ImageCompleteUtil
; jfield ImageWaitCompleteUtil logUtil timeDelayHelper allTimeDelayHelper
Global ImageWaitCompleteUtil__sinit% = 0
Function ImageWaitCompleteUtil__clinit%()
    If (ImageWaitCompleteUtil__sinit <> 0) Then
        Return 0
    EndIf
    ImageWaitCompleteUtil__sinit = 1
    ImageCompleteUtil__clinit()
    Return 0
    Return 0
End Function
Function ImageWaitCompleteUtil__initFields%(this%)
    ImageWaitCompleteUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageWaitCompleteUtil__uset_timeDelayHelper(this, TimeDelayHelper__new_1(18000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageWaitCompleteUtil__uset_allTimeDelayHelper(this, TimeDelayHelper__new_1(120000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageWaitCompleteUtil__init_0%(this%)
    ImageCompleteUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageWaitCompleteUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ImageWaitCompleteUtil__new_0%()
    Local this%
    ImageWaitCompleteUtil__clinit()
    this = jnew(jcid_ImageWaitCompleteUtil, jsize_ImageWaitCompleteUtil)
    ImageWaitCompleteUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageWaitCompleteUtil__m_waitForImage_2__pOS%(this%, p_image%, p_name%)
    Local l_image%, l_name%
    l_image = p_image
    l_name = p_name
    jm_setStartTimeTNT_0(ImageWaitCompleteUtil__uget_timeDelayHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_waitForATime_3__hOSO(this, l_image, l_name, ImageWaitCompleteUtil__uget_timeDelayHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageWaitCompleteUtil__m_handleTimeout_1__pS%(this%, p_name%)
    Local l_name%
    l_name = p_name
    If (jm_isTimeTNT_0(ImageWaitCompleteUtil__uget_timeDelayHelper(this)) <> 0) Then
        jthrow(Exception__new_1(jr_concat(jr_str(jls_53cba2d3a677edf1), l_name)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageWaitCompleteUtil__m_waitForATime_3__pOSO%(this%, p_image%, p_name%, p_timeDelayHelper%)
    Local l_image%, l_name%, l_timeDelayHelper%, l_playnImage%, l_playnCoreImage%, jt_0%
    l_image = p_image
    l_name = p_name
    l_timeDelayHelper = p_timeDelayHelper
    l_playnImage = l_image
    l_playnCoreImage = jm_getImage_0(l_playnImage)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        jt_0 = (jm_isReady_0(l_playnCoreImage) = 0)
        If Not jt_0 Then
            jt_0 = ((jm_width_0(l_playnCoreImage) + jm_height_0(l_playnCoreImage)) <= 0)
        EndIf
        If Not jt_0 Then Exit
        If (jm_isTimeTNT_0(l_timeDelayHelper) <> 0) Then
            jthrow(Exception__new_1(jr_concat(jr_str(jls_3ecc7ea1d745b6b9), l_name)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isReady_0(l_image) = 0) Then
        jm_init_1__hU(l_image, jm_getImage_0(l_image))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function ImageWaitCompleteUtil__m_waitForAll_0%(this%)
    Local l_hashtable%, l_objectArray%, l_size%, l_index%, jfirst_N73906%
    jm_setStartTimeTNT_0(ImageWaitCompleteUtil__uget_allTimeDelayHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashtable = jm_getHashtableP_0(GameFeatureImageCacheFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectArray = jm_getKeysAsArray_1__hO(HashtableUtil__s_getInstance_0(), l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_objectArray)
    PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_f411dad4a61db7fc), jr_strOfLong(l_size)), this, jr_str(jls_f92e4875021a4531))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N73906 = 1
    Repeat
        If (Not jfirst_N73906) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73906 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_waitForATime_3__hOOO(this, jm_get_1__hO(l_hashtable, jr_aget(l_objectArray, l_index)), jr_aget(l_objectArray, l_index), ImageWaitCompleteUtil__uget_allTimeDelayHelper(this))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_3ecc7ea1d745b6b9 "waitFor: Timeout Waiting or GameHtmlHasLoadedResourcesProcessor does not have this Image: "
; jstr jls_53cba2d3a677edf1 "isReady: Timeout Waiting or GameHtmlHasLoadedResourcesProcessor does not have this Image: "
; jstr jls_f411dad4a61db7fc "Image Total: "
; jstr jls_f92e4875021a4531 "waitForAll"

