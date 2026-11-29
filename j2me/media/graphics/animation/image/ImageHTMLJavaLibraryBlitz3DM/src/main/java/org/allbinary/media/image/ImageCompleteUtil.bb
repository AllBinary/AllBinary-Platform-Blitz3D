; jpackage org.allbinary.media.image
; jclass ImageCompleteUtil extends Object
; jfield ImageCompleteUtil timeDelayHelper allTimeDelayHelper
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
    ImageCompleteUtil__uset_timeDelayHelper(this, TimeDelayHelper__new_1(18000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCompleteUtil__uset_allTimeDelayHelper(this, TimeDelayHelper__new_1(120000))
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
    jm_setStartTime_0(ImageCompleteUtil__uget_timeDelayHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_waitForATime_3__hOSO(this, l_image, l_name, ImageCompleteUtil__uget_timeDelayHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCompleteUtil__m_isReady_3__pOSO%(this%, p_image%, p_name%, p_timeDelayHelper%)
    Local l_image%, l_name%, l_timeDelayHelper%, l_playnImage%, jt_0%
    l_image = p_image
    l_name = p_name
    l_timeDelayHelper = p_timeDelayHelper
    l_playnImage = l_image
    jt_0 = (jm_isReady_0(jm_getImage_0(l_playnImage)) = 0)
    If jt_0 Then
        jt_0 = ((jm_width_0(jm_getImage_0(l_playnImage)) + jm_height_0(jm_getImage_0(l_playnImage))) = 0)
    EndIf
    If jt_0 Then
        If (jm_isTime_0(l_timeDelayHelper) <> 0) Then
            jthrow(Exception__new_1(jr_concat(jr_str(jls_53cba2d3a677edf1), l_name)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    Return 1
    Return 0
    Return 0
End Function
Function ImageCompleteUtil__m_waitForATime_3__pOSO%(this%, p_image%, p_name%, p_timeDelayHelper%)
    Local l_image%, l_name%, l_timeDelayHelper%, l_playnImage%, jt_0%
    l_image = p_image
    l_name = p_name
    l_timeDelayHelper = p_timeDelayHelper
    l_playnImage = l_image
    Repeat
        jt_0 = (jm_isReady_0(jm_getImage_0(l_playnImage)) = 0)
        If jt_0 Then
            jt_0 = ((jm_width_0(jm_getImage_0(l_playnImage)) + jm_height_0(jm_getImage_0(l_playnImage))) = 0)
        EndIf
        If Not jt_0 Then Exit
        If (jm_isTime_0(l_timeDelayHelper) <> 0) Then
            jthrow(Exception__new_1(jr_concat(jr_str(jls_3ecc7ea1d745b6b9), l_name)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCompleteUtil__m_waitForAll_0%(this%)
    Local l_hashtable%, l_objectArray%, l_size%, l_index%, jfirst_N72891%
    jm_setStartTime_0(ImageCompleteUtil__uget_allTimeDelayHelper(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashtable = jm_getHashtable_0(GameFeatureImageCacheFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_objectArray = jm_getKeysAsArray_1__hO(HashtableUtil__s_getInstance_0(), l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_objectArray)
    PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_1fd3281c981e4608), jr_strOfLong(l_size)), this, jr_str(jls_f92e4875021a4531))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72891 = 1
    Repeat
        If (Not jfirst_N72891) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72891 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jm_waitForATime_3__hOOO(this, jm_get_1__hO(l_hashtable, jr_aget(l_objectArray, l_index)), jr_aget(l_objectArray, l_index), ImageCompleteUtil__uget_allTimeDelayHelper(this))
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
; jstr jls_1fd3281c981e4608 "Total: "
; jstr jls_3ecc7ea1d745b6b9 "waitFor: Timeout Waiting or GameHtmlHasLoadedResourcesProcessor does not have this Image: "
; jstr jls_53cba2d3a677edf1 "isReady: Timeout Waiting or GameHtmlHasLoadedResourcesProcessor does not have this Image: "
; jstr jls_f92e4875021a4531 "waitForAll"

