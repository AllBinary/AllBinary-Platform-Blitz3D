; jpackage org.allbinary.logic.java.help
; jclass JavaHelpUtil extends Object
; jfield JavaHelpUtil logUtil point dimension contextSensitiveHelpActionEvent commonStrings
Global JavaHelpUtil__sinit% = 0
Global JavaHelpUtil__sv_instance% = 0
Function JavaHelpUtil__sget_instance%()
    JavaHelpUtil__clinit()
    Return JavaHelpUtil__sv_instance
    Return 0
End Function
Function JavaHelpUtil__sset_instance%(v%)
    JavaHelpUtil__clinit()
    JavaHelpUtil__sv_instance = v
    Return v
    Return 0
End Function
Function JavaHelpUtil__clinit%()
    If (JavaHelpUtil__sinit <> 0) Then
        Return 0
    EndIf
    JavaHelpUtil__sinit = 1
    Object__clinit()
    JavaHelpUtil__sv_instance = JavaHelpUtil__new_0()
    Return 0
    Return 0
End Function
Function JavaHelpUtil__initFields%(this%)
    JavaHelpUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    JavaHelpUtil__uset_point(this, Point__new_2(0, 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    JavaHelpUtil__uset_dimension(this, Dimension__new_2(640, 480))
    If (jexc <> 0) Then
        Return 0
    EndIf
    JavaHelpUtil__uset_contextSensitiveHelpActionEvent(this, ActionEvent__new_3(JLabel__new_0(), ActionEvent__sget_ACTION_FIRST(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    JavaHelpUtil__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function JavaHelpUtil__s_getInstance_0%()
    JavaHelpUtil__clinit()
    Return JavaHelpUtil__sget_instance()
    Return 0
    Return 0
End Function
Function JavaHelpUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    JavaHelpUtil__initFields(this)
    Return 0
    Return 0
End Function
Function JavaHelpUtil__new_0%()
    Local this%
    JavaHelpUtil__clinit()
    this = jnew(jcid_JavaHelpUtil, jsize_JavaHelpUtil)
    JavaHelpUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function JavaHelpUtil__m_getHelpSet_1__pS%(this%, p_filePath%)
    Local l_filePath%, l_helpSetURI%, l_helpSetURL%, jt_0%, l_e%
    l_filePath = p_filePath
    Repeat
        l_helpSetURI = jm_toURI_0(File__new_1(l_filePath))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_helpSetURL = jm_toURL_0(l_helpSetURI)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_getHelpSet_1__hO(this, l_helpSetURL)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(JavaHelpUtil__uget_logUtil(this), jgetf_EXCEPTION(JavaHelpUtil__uget_commonStrings(this)), JavaHelpUtil__s_getInstance_0(), jr_str(jls_cdaeeeba9b4a4c5e), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function JavaHelpUtil__m_getHelpSet_1__pO%(this%, p_url%)
    Local l_url%, jt_0%, l_e%
    l_url = p_url
    Repeat
        Return HelpSet__new_2(0, l_url)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(JavaHelpUtil__uget_logUtil(this), jgetf_EXCEPTION(JavaHelpUtil__uget_commonStrings(this)), JavaHelpUtil__s_getInstance_0(), jr_str(jls_cdaeeeba9b4a4c5e), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function JavaHelpUtil__m_show_1__pO%(this%, p_helpSet%)
    Local l_helpSet%, l_helpBroker%, jt_0%, l_e%
    l_helpSet = p_helpSet
    Repeat
        l_helpBroker = jm_createHelpBroker_0(l_helpSet)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setLocation_1__hO(l_helpBroker, JavaHelpUtil__uget_point(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setSize_1__hO(l_helpBroker, JavaHelpUtil__uget_dimension(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_actionPerformed_1__hO(DisplayHelpFromSource__new_1(l_helpBroker), JavaHelpUtil__uget_contextSensitiveHelpActionEvent(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(JavaHelpUtil__uget_logUtil(this), jr_str(jls_d6cfa87d50bc7f92), JavaHelpUtil__s_getInstance_0(), jr_str(jls_a7dd12b1dab17d25))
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
        jm_put_4__hSOSU(JavaHelpUtil__uget_logUtil(this), jgetf_EXCEPTION(JavaHelpUtil__uget_commonStrings(this)), JavaHelpUtil__s_getInstance_0(), jr_str(jls_a7dd12b1dab17d25), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function JavaHelpUtil__s_main_1__pA%(p_args%)
    Local l_args%, l_javaHelpUtil%, jt_0%, l_e%
    JavaHelpUtil__clinit()
    l_args = p_args
    Repeat
        l_javaHelpUtil = JavaHelpUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_show_1__hO(l_javaHelpUtil, jm_getHelpSet_1__hS(l_javaHelpUtil, jr_str(jls_440803548e74a552)))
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
; jstr jls_440803548e74a552 "G:/mnt/bc/mydev/working/automation/InputAutomationJavaApplication/AllBinaryInputAutomationHelp/AllBinaryInputAutomation.hs"
; jstr jls_a7dd12b1dab17d25 "show"
; jstr jls_cdaeeeba9b4a4c5e "set"
; jstr jls_d6cfa87d50bc7f92 "CSH Action"

