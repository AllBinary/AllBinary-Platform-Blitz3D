; jpackage org.allbinary.input.automation.module
; jclass TestInputAutomationWorker extends Object
; jfield TestInputAutomationWorker captureWorker imageComparisonWorker motionRectanglesWorker changedPixelsImageComparisonResultsWorker saveMotionRectanglesAsImagesWorker moveMouseToFirstMotionRectanglesResultsWorker
Global TestInputAutomationWorker__sinit% = 0
Function TestInputAutomationWorker__clinit%()
    If (TestInputAutomationWorker__sinit <> 0) Then
        Return 0
    EndIf
    TestInputAutomationWorker__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function TestInputAutomationWorker__initFields%(this%)
    Return 0
    Return 0
End Function
Function TestInputAutomationWorker__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestInputAutomationWorker__initFields(this)
    TestInputAutomationWorker__uset_captureWorker(this, ScreenCaptureImagesWorker__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestInputAutomationWorker__uset_changedPixelsImageComparisonResultsWorker(this, SaveImageComparisonWorker__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestInputAutomationWorker__uset_saveMotionRectanglesAsImagesWorker(this, SaveMotionRectanglesResultsWorker__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    TestInputAutomationWorker__uset_moveMouseToFirstMotionRectanglesResultsWorker(this, TestInputForMotionRectanglesResultsWorker__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(TestInputAutomationWorker__uget_motionRectanglesWorker(this), TestInputAutomationWorker__uget_saveMotionRectanglesAsImagesWorker(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(TestInputAutomationWorker__uget_motionRectanglesWorker(this), TestInputAutomationWorker__uget_moveMouseToFirstMotionRectanglesResultsWorker(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(TestInputAutomationWorker__uget_imageComparisonWorker(this), TestInputAutomationWorker__uget_changedPixelsImageComparisonResultsWorker(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(TestInputAutomationWorker__uget_imageComparisonWorker(this), TestInputAutomationWorker__uget_motionRectanglesWorker(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addListenerInterface_1__hO(TestInputAutomationWorker__uget_captureWorker(this), TestInputAutomationWorker__uget_imageComparisonWorker(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TestInputAutomationWorker__new_0%()
    Local this%
    TestInputAutomationWorker__clinit()
    this = jnew(jcid_TestInputAutomationWorker, jsize_TestInputAutomationWorker)
    TestInputAutomationWorker__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

