; jpackage org.allbinary.logic.string.regex.replace
; jclass Replace extends Object
; jfield Replace logUtil j2seUtil REPLACERS_ ALL FOUND_KEY hashMap
Global Replace__sinit% = 0
Function Replace__clinit%()
    If (Replace__sinit <> 0) Then
        Return 0
    EndIf
    Replace__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Replace__initFields%(this%)
    Replace__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Replace__uset_j2seUtil(this, J2SEUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Replace__uset_REPLACERS_(this, jr_str(jls_20e4676c1b6d8572))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Replace__uset_ALL(this, jr_str(jls_a181a603769c1f98))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Replace__uset_FOUND_KEY(this, jr_str(jls_fcdf93786997fd46))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Replace__init_2%(this%, p_key%, p_value%)
    Local l_key%, l_value%, jt_0%, jt_1%, jt_2%, jt_3%
    l_key = p_key
    l_value = p_value
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Replace__initFields(this)
    Replace__uset_hashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_2 = Replace__uget_hashMap(this)
    jt_0 = jr_newArray(1)
    jr_aput(jt_0, 0, l_key)
    jt_3 = jt_0
    jt_1 = jr_newArray(1)
    jr_aput(jt_1, 0, l_value)
    jm_put_2__hAA(jt_2, jt_3, jt_1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Replace__new_2%(p_key%, p_value%)
    Local this%
    Replace__clinit()
    this = jnew(jcid_Replace, jsize_Replace)
    Replace__init_2(this, p_key, p_value)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Replace__init_b_2%(this%, p_keys%, p_values%)
    Local l_keys%, l_values%
    l_keys = p_keys
    l_values = p_values
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Replace__initFields(this)
    Replace__uset_hashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hAA(Replace__uget_hashMap(this), l_keys, l_values)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Replace__new_b_2%(p_keys%, p_values%)
    Local this%
    Replace__clinit()
    this = jnew(jcid_Replace, jsize_Replace)
    Replace__init_b_2(this, p_keys, p_values)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Replace__init_1%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Replace__initFields(this)
    Replace__uset_hashMap(this, l_hashMap)
    Return 0
    Return 0
End Function
Function Replace__new_1%(p_hashMap%)
    Local this%
    Replace__clinit()
    this = jnew(jcid_Replace, jsize_Replace)
    Replace__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Replace__m_all_1__pS%(this%, p_replace%)
    Local l_replace%
    l_replace = p_replace
    Return jm_upTo_2__hSI(this, l_replace, Integer__sget_MIN_VALUE())
    Return 0
    Return 0
End Function
Function Replace__m_upTo_2__pSI%(this%, p_replace%, p_total%)
    Local l_replace%, l_total%, l_newStringBuffer%, l_totalNumberOfReplaces%, l_keys%, l_values%
    Local l_keyArray%, l_size%, l_index2%, jfirst_N70836%, l_foundTotal%, l_index%, l_nextKey%
    Local l_end%, l_nextSecondKey%, l_begin2%, l_begin%, l_end2%
    l_replace = p_replace
    l_total = p_total
    l_newStringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalNumberOfReplaces = 0
    l_keys = 0
    l_values = 0
    l_keyArray = jm_getHashMapAsArray_1__hO(Replace__uget_j2seUtil(this), Replace__uget_hashMap(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_keyArray)
    l_index2 = 0
    jfirst_N70836 = 1
    Repeat
        If (Not jfirst_N70836) Then
            l_index2 = (l_index2 + 1)
        EndIf
        jfirst_N70836 = 0
        If (Not (l_index2 < l_size)) Then
            Exit
        EndIf
        l_keys = jr_aget(l_keyArray, l_index2)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_values = jm_get_1__hA(Replace__uget_hashMap(this), l_keys)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_foundTotal = 0
        l_index = 0
        l_nextKey = 0
        l_end = 0
        l_nextSecondKey = 0
        l_begin2 = 0
        While (l_index < jm_length_0(l_replace))
            l_begin = jm_indexOf_2__hSI(l_replace, jr_aget(l_keys, 0), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_begin <> ($FFFFFFFF)) Then
                l_foundTotal = (l_foundTotal + 1)
                If (jlrem(l_foundTotal, 100) = 0) Then
                    jr_println(jr_concat(Replace__uget_FOUND_KEY(this), jr_strOfLong(l_foundTotal)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                l_nextKey = jr_aget(l_keys, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_end = (l_begin + jm_length_0(l_nextKey))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_delete_2__hII(l_newStringBuffer, 0, jm_length_0(l_newStringBuffer))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_newStringBuffer, jm_substring_2__hII(l_replace, 0, l_begin))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_newStringBuffer, jr_aget(l_values, 0))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_index = jm_length_0(l_newStringBuffer)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_newStringBuffer, jm_substring_2__hII(l_replace, l_end, jm_length_0(l_replace)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_replace = jm_toString_0(l_newStringBuffer)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jr_alen(l_keys) > 1) Then
                    l_nextSecondKey = jr_aget(l_keys, 1)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_begin2 = jm_indexOf_2__hSI(l_replace, l_nextSecondKey, l_index)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (l_begin2 <> ($FFFFFFFF)) Then
                        l_end2 = (l_begin2 + jm_length_0(l_nextSecondKey))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_delete_2__hII(l_newStringBuffer, 0, jm_length_0(l_newStringBuffer))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_append_1__hS(l_newStringBuffer, jm_substring_2__hII(l_replace, 0, l_begin2))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_append_1__hS(l_newStringBuffer, jr_aget(l_values, 1))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        l_index = jm_length_0(l_newStringBuffer)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        jm_append_1__hS(l_newStringBuffer, jm_substring_2__hII(l_replace, l_end2, jm_length_0(l_replace)))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        l_replace = jm_toString_0(l_newStringBuffer)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                EndIf
                l_totalNumberOfReplaces = (l_totalNumberOfReplaces + 1)
                If ((l_total <> Integer__sget_MIN_VALUE()) And (l_totalNumberOfReplaces >= l_total)) Then
                    Exit
                EndIf
            Else
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_totalNumberOfReplaces > 0) Then
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_REPLACE(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(Replace__uget_logUtil(this), jr_concat(jr_str(jls_237a9dc380294fc6), jr_strOfLong(l_totalNumberOfReplaces)), this, Replace__uget_ALL(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    Return l_replace
    Return 0
    Return 0
End Function
Function Replace__m_line_1__pS%(this%, p_replace%)
    Local l_replace%, l_newStringBuffer%, l_totalNumberOfReplaces%, l_key%, l_value%, l_keyArray%
    Local l_size%, l_index2%, jfirst_N72844%, l_index%, l_begin%, l_end%
    l_replace = p_replace
    l_newStringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalNumberOfReplaces = 0
    l_key = 0
    l_value = 0
    l_keyArray = jm_getHashMapAsArray_1__hO(Replace__uget_j2seUtil(this), Replace__uget_hashMap(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_keyArray)
    l_index2 = 0
    jfirst_N72844 = 1
    Repeat
        If (Not jfirst_N72844) Then
            l_index2 = (l_index2 + 1)
        EndIf
        jfirst_N72844 = 0
        If (Not (l_index2 < l_size)) Then
            Exit
        EndIf
        l_key = jr_aget(l_keyArray, l_index2)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_value = jm_get_1__hS(Replace__uget_hashMap(this), l_key)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        While (l_index < jm_length_0(l_replace))
            jm_delete_2__hII(l_newStringBuffer, 0, jm_length_0(l_newStringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_begin = jm_indexOf_2__hSI(l_replace, l_key, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_begin <> ($FFFFFFFF)) Then
                jr_println(Replace__uget_FOUND_KEY(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_end = (String__m_indexOfChar_2(l_replace, 10, (l_begin + jm_length_0(l_key))) + 1)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_end >= 0) Then
                    jm_append_1__hS(l_newStringBuffer, jm_substring_2__hII(l_replace, 0, l_begin))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_index = jm_length_0(l_newStringBuffer)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_newStringBuffer, jm_substring_2__hII(l_replace, l_end, jm_length_0(l_replace)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_replace = jm_toString_0(l_newStringBuffer)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_totalNumberOfReplaces = (l_totalNumberOfReplaces + 1)
                EndIf
            Else
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_REPLACE(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(Replace__uget_logUtil(this), jr_concat(jr_str(jls_237a9dc380294fc6), jr_strOfLong(l_totalNumberOfReplaces)), this, Replace__uget_ALL(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return l_replace
    Return 0
    Return 0
End Function
Function Replace__s_main_1__pA%(p_args%)
    Local l_args%, l_stringUtil%, l_appUrlGlobals%, l_testString%, l_replace%, l_replaceCat%
    Local jt_0%, l_e%
    Replace__clinit()
    l_args = p_args
    Repeat
        l_stringUtil = StringUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_appUrlGlobals = AppUrlGlobals__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setWebappPath_1__hS(l_appUrlGlobals, jr_str(jls_6db30d65ede685bf))
        If (jexc <> 0) Then
            Exit
        EndIf
        URLGLOBALS__s_init_1__hO(l_appUrlGlobals)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_testString = jr_str(jls_e06660317c749291)
        l_replace = Replace__new_2(jr_str(jls_5161ebb0cce4b798), jr_str(jls_241c28662bda0e2b))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_println(jr_concat(jr_str(jls_64083df5b5d2a181), l_testString))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_testString = jm_all_1__hS(l_replace, l_testString)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_println(jr_concat(jr_str(jls_6535a3085966af97), l_testString))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_replaceCat = Replace__new_2(jr_str(jls_241c28662bda0e2b), jgetf_EMPTY_STRING(l_stringUtil))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_testString = jm_all_1__hS(l_replaceCat, l_testString)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_println(jr_concat(jr_str(jls_6535a3085966af97), l_testString))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_20e4676c1b6d8572 "Replacers: "
; jstr jls_237a9dc380294fc6 "Total Number Of Replaces: "
; jstr jls_241c28662bda0e2b "abcdefghijklmnopqrstuxwxyzabcdefghijklmnopqrstuxwxyz"
; jstr jls_5161ebb0cce4b798 "gun"
; jstr jls_64083df5b5d2a181 "Old String: "
; jstr jls_6535a3085966af97 "New String: "
; jstr jls_6db30d65ede685bf "G:/mnt/bc/mydev/work/allbinary_src/ToolsJavaLibrary/tools"
; jstr jls_a181a603769c1f98 "all"
; jstr jls_e06660317c749291 "~0022super gun~0022 big tank ~0022goodgunriflegun"
; jstr jls_fcdf93786997fd46 "found key total: "

