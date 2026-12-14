; jpackage org.allbinary.image
; jclass ImageCacheBase extends Object
; jfield ImageCacheBase logUtil imageFactory hashtable SIZE widths heights listOfList availableListOfList volume nextIndex
Global ImageCacheBase__sinit% = 0
Function ImageCacheBase__clinit%()
    If (ImageCacheBase__sinit <> 0) Then
        Return 0
    EndIf
    ImageCacheBase__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ImageCacheBase__initFields%(this%)
    ImageCacheBase__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCacheBase__uset_imageFactory(this, ImageFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCacheBase__uset_hashtable(this, jm_createHashtable_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCacheBase__uset_SIZE(this, 128)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCacheBase__uset_widths(this, jr_newArray(ImageCacheBase__uget_SIZE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCacheBase__uset_heights(this, jr_newArray(ImageCacheBase__uget_SIZE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCacheBase__uset_listOfList(this, jr_newArray(ImageCacheBase__uget_SIZE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCacheBase__uset_availableListOfList(this, jr_newArray(ImageCacheBase__uget_SIZE(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCacheBase__uset_volume(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCacheBase__uset_nextIndex(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCacheBase__init_0%(this%)
    Local l_index%, jfirst_N74894%, jfirst_N75036%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ImageCacheBase__initFields(this)
    l_index = (jr_alen(ImageCacheBase__uget_listOfList(this)) - 1)
    jfirst_N74894 = 1
    Repeat
        If (Not jfirst_N74894) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N74894 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jr_aset(ImageCacheBase__uget_listOfList(this), l_index, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (jr_alen(ImageCacheBase__uget_availableListOfList(this)) - 1)
    jfirst_N75036 = 1
    Repeat
        If (Not jfirst_N75036) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N75036 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jr_aset(ImageCacheBase__uget_availableListOfList(this), l_index, BasicArrayListD__new_0())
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
Function ImageCacheBase__new_0%()
    Local this%
    ImageCacheBase__clinit()
    this = jnew(jcid_ImageCacheBase, jsize_ImageCacheBase)
    ImageCacheBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ImageCacheBase__m_getImage_1__pO%(this%, p_resourceId%)
    Local l_resourceId%, l_imageCanBeNull%
    l_resourceId = p_resourceId
    l_imageCanBeNull = jm_get_1__hO__xAny(ImageCacheBase__uget_hashtable(this), l_resourceId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_imageCanBeNull = 0) Then
        Return NullImage__sget_NULL_IMAGE()
    EndIf
    Return l_imageCanBeNull
    Return 0
    Return 0
End Function
Function ImageCacheBase__m_releaseAll_0%(this%)
    Local l_index%, jfirst_N75392%
    l_index = (jr_alen(ImageCacheBase__uget_listOfList(this)) - 1)
    jfirst_N75392 = 1
    Repeat
        If (Not jfirst_N75392) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N75392 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        jm_clear_0(jr_aget(ImageCacheBase__uget_availableListOfList(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addAllList_1__hO(jr_aget(ImageCacheBase__uget_availableListOfList(this), l_index), jr_aget(ImageCacheBase__uget_listOfList(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(ImageCacheBase__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_6ad3c76a86bc3be4)), jm_toString_0(this))), this, jr_str(jls_78bef2f5eb31a88a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCacheBase__m_getIndexWH_2__pII%(this%, p_width%, p_height%)
    Local l_width%, l_height%, l_foundIndex%, l_size%, l_index%, jfirst_N75771%, jt_0%
    l_width = p_width
    l_height = p_height
    l_foundIndex = ($FFFFFFFF)
    l_size = jr_alen(ImageCacheBase__uget_widths(this))
    l_index = 0
    jfirst_N75771 = 1
    Repeat
        If (Not jfirst_N75771) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75771 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jt_0 = (jr_aget(ImageCacheBase__uget_widths(this), l_index) = l_width)
        If jt_0 Then
            jt_0 = (jr_aget(ImageCacheBase__uget_heights(this), l_index) = l_height)
        EndIf
        If jt_0 Then
            l_foundIndex = l_index
            Return l_foundIndex
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_foundIndex
    Return 0
    Return 0
End Function
Function ImageCacheBase__m_getFromAvailable_3__pIII%(this%, p_foundIndex%, p_width%, p_height%)
    Local l_foundIndex%, l_width%, l_height%, l_list%
    l_foundIndex = p_foundIndex
    l_width = p_width
    l_height = p_height
    If (l_foundIndex <> ($FFFFFFFF)) Then
        If (jm_size_0(jr_aget(ImageCacheBase__uget_availableListOfList(this), l_foundIndex)) > 0) Then
            l_list = jr_aget(ImageCacheBase__uget_availableListOfList(this), l_foundIndex)
            If (jexc <> 0) Then
                Return 0
            EndIf
            Return jm_removeAt_1__hI(l_list, (jm_size_0(l_list) - 1))
        EndIf
    EndIf
    Return NullImage__sget_NULL_IMAGE()
    Return 0
    Return 0
End Function
Function ImageCacheBase__m_get_3__pSII%(this%, p_caller%, p_width%, p_height%)
    Local l_caller%, l_width%, l_height%
    l_caller = p_caller
    l_width = p_width
    l_height = p_height
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCacheBase__m_getWithKey_1__pO%(this%, p_key%)
    Local l_key%
    l_key = p_key
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ImageCacheBase__m_createImage_3__pSII%(this%, p_caller%, p_width%, p_height%)
    Local l_caller%, l_width%, l_height%
    l_caller = p_caller
    l_width = p_width
    l_height = p_height
    Return jm_createImage_3__hSII(ImageCacheBase__uget_imageFactory(this), l_caller, l_width, l_height)
    Return 0
    Return 0
End Function
Function ImageCacheBase__m_createImageFromInputStream_2__pOO%(this%, p_key%, p_inputStream%)
    Local l_key%, l_inputStream%
    l_key = p_key
    l_inputStream = p_inputStream
    Return jm_createImageFromInputStream_2__hOO__xAny_InputStream(ImageCacheBase__uget_imageFactory(this), l_key, l_inputStream)
    Return 0
    Return 0
End Function
Function ImageCacheBase__m_toString_0%(this%)
    Local l_stringBuffer%, l_index%, jfirst_N76912%, l_width%, l_height%, l_total%, l_totalAvailable%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = (ImageCacheBase__uget_nextIndex(this) - 1)
    jfirst_N76912 = 1
    Repeat
        If (Not jfirst_N76912) Then
            l_index = (l_index - 1)
        EndIf
        jfirst_N76912 = 0
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_width = jr_aget(ImageCacheBase__uget_widths(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_height = jr_aget(ImageCacheBase__uget_heights(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_total = jm_size_0(jr_aget(ImageCacheBase__uget_listOfList(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_totalAvailable = jm_size_0(jr_aget(ImageCacheBase__uget_availableListOfList(this), l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_47582acae829a323))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_width)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_4d4c03648872b26a))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_height)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_TOTAL_LABEL(CommonLabels__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_total)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jr_str(jls_0ac9f78098c2275f))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_totalAvailable)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function ImageCacheBase__m_getHashtableP_0%(this%)
    Return ImageCacheBase__uget_hashtable(this)
    Return 0
    Return 0
End Function
Function ImageCacheBase__m_init_1__pO%(this%, p_image%)
    Local l_image%
    l_image = p_image
    Return 0
    Return 0
End Function
Function ImageCacheBase__m_initProgress_0%(this%)
    Return 0
    Return 0
End Function
; jstr jls_0ac9f78098c2275f " available: "
; jstr jls_47582acae829a323 " w: "
; jstr jls_4d4c03648872b26a " h: "
; jstr jls_6ad3c76a86bc3be4 "ImageCache: "
; jstr jls_78bef2f5eb31a88a "releaseAll"

