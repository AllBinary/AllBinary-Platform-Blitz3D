; jpackage org.allbinary.business.advertisement
; jclass Advertisements extends Object
; jfield Advertisements bannerList pageList myRandomFactory
Global Advertisements__sinit% = 0
Function Advertisements__clinit%()
    If (Advertisements__sinit <> 0) Then
        Return 0
    EndIf
    Advertisements__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Advertisements__initFields%(this%)
    Advertisements__uset_bannerList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Advertisements__uset_pageList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Advertisements__uset_myRandomFactory(this, MyRandomFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Advertisements__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Advertisements__initFields(this)
    Return 0
End Function
Function Advertisements__new_0%()
    Local this%
    Advertisements__clinit()
    this = jnew(jcid_Advertisements, jsize_Advertisements)
    Advertisements__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Advertisements__m_addPage_1__pO%(this%, p_advertisementProcessorInterface%)
    Local l_advertisementProcessorInterface%
    l_advertisementProcessorInterface = p_advertisementProcessorInterface
    If (jm_contains_1__hO__xAdvertisementProcessorInterface(Advertisements__uget_pageList(this), l_advertisementProcessorInterface) = 0) Then
        jm_add_1__hO__xAdvertisementProcessorInterface(Advertisements__uget_pageList(this), l_advertisementProcessorInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Advertisements__m_startRandomPage_0%(this%)
    Local l_size%, l_random%, l_advertisementProcessorInterface%
    l_size = jm_size_0(Advertisements__uget_pageList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_size > 0) Then
        l_random = jm_getAbsoluteNextInt_1__hI(Advertisements__uget_myRandomFactory(this), l_size)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_advertisementProcessorInterface = jr_aget(jgetf_objectArray(Advertisements__uget_pageList(this)), l_random)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_start_0(l_advertisementProcessorInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Advertisements__m_processRandomPage_0%(this%)
    Local l_size%, l_random%, l_advertisementProcessorInterface%
    If (jm_isLocked_0(LockedUtil__s_getInstance_0()) <> 0) Then
        l_size = jm_size_0(Advertisements__uget_pageList(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (l_size > 0) Then
            l_random = jm_getAbsoluteNextInt_1__hI(Advertisements__uget_myRandomFactory(this), l_size)
            If (jexc <> 0) Then
                Return 0
            EndIf
            l_advertisementProcessorInterface = jr_aget(jgetf_objectArray(Advertisements__uget_pageList(this)), l_random)
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_process_0(l_advertisementProcessorInterface)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Advertisements__m_stopAllPage_0%(this%)
    Local l_index%, jfirst_N67521%, l_advertisementProcessorInterface%
    l_index = jm_size_0(Advertisements__uget_pageList(this))
    jfirst_N67521 = 1
    Repeat
        jfirst_N67521 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_advertisementProcessorInterface = jr_aget(jgetf_objectArray(Advertisements__uget_pageList(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_stop_0(l_advertisementProcessorInterface)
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
Function Advertisements__m_addBanner_1__pO%(this%, p_advertisementProcessorInterface%)
    Local l_advertisementProcessorInterface%
    l_advertisementProcessorInterface = p_advertisementProcessorInterface
    If (jm_contains_1__hO__xAdvertisementProcessorInterface(Advertisements__uget_bannerList(this), l_advertisementProcessorInterface) = 0) Then
        jm_add_1__hO__xAdvertisementProcessorInterface(Advertisements__uget_bannerList(this), l_advertisementProcessorInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function Advertisements__m_startAll_0%(this%)
    Local l_index%, jfirst_N67835%, l_advertisementProcessorInterface%
    l_index = jm_size_0(Advertisements__uget_bannerList(this))
    jfirst_N67835 = 1
    Repeat
        jfirst_N67835 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_advertisementProcessorInterface = jr_aget(jgetf_objectArray(Advertisements__uget_bannerList(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_start_0(l_advertisementProcessorInterface)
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
Function Advertisements__m_stopAllBanner_0%(this%)
    Local l_index%, jfirst_N68024%, l_advertisementProcessorInterface%
    l_index = jm_size_0(Advertisements__uget_bannerList(this))
    jfirst_N68024 = 1
    Repeat
        jfirst_N68024 = 0
        l_index = l_index - 1
        If (Not (l_index >= 0)) Then
            Exit
        EndIf
        l_advertisementProcessorInterface = jr_aget(jgetf_objectArray(Advertisements__uget_bannerList(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_stop_0(l_advertisementProcessorInterface)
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
Function Advertisements__m_getBanner_1__pI%(this%, p_index%)
    Local l_index%, l_advertisementProcessorInterface%
    l_index = p_index
    l_advertisementProcessorInterface = jr_aget(jgetf_objectArray(Advertisements__uget_bannerList(this)), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_advertisementProcessorInterface
    Return 0
    Return 0
End Function
Function Advertisements__m_stopAll_0%(this%)
    jm_stopAllBanner_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_stopAllPage_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

