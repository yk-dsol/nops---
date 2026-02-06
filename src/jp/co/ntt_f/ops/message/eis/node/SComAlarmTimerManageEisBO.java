package jp.co.ntt_f.ops.message.eis.node;

import jp.co.ntt_f.ops.base.message.eis.AbstractEisMessage;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessageItem;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.NodeCommonHeader;
import jp.co.ntt_f.ops.message.eis.node.items.AlmsId;
import jp.co.ntt_f.ops.message.eis.node.items.OrikaeFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TaiouId;
import jp.co.ntt_f.ops.message.eis.node.items.TaskId;
import jp.co.ntt_f.ops.message.eis.node.items.TuchiIntval;
import jp.co.ntt_f.ops.message.eis.node.items.TuchiMtm;
import jp.co.nttcom.raspberry.integration.systemconnection.IConnectionPathInfo;
//III-V1-4 対応 追加開始
import jp.co.nttcom.raspberry.integration.systemconnection.messagedefinition.MessageFormatInfo;
//III-V1-4 対応 追加終了

/**
 * <p>[概 要] アラームタイマ管理機能ビジネスオブジェクト</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1</p>
 * <p>[履 歴] 2017/05/12 III-V1-4 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 葛西　孝史
 * @author 2017/05/12 小池 弘幸 III-V1-4 変更
 */
public class SComAlarmTimerManageEisBO extends AbstractNodeMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComAlarmTimerManageEisBO.java,v 1.2 2017/05/17 04:16:19 h-koike Exp $";

    /**
     * この電文のメッセージIDです。
     */
    public static final EisMessageId MESSAGE_ID = new EisMessageId("HF4109");
    
    /**
     * アラーム設定IDです。
     */
    private AlmsId almsId = AlmsId.NULL;

    /**
     * 通知時間です。
     */
    private TuchiMtm tuchiMtm = TuchiMtm.NULL;

    /**
     * 通知間隔です。
     */
    private TuchiIntval tuchiIntval = TuchiIntval.NULL;

    /**
     * 繰り返し有効フラグです。
     */
    private OrikaeFlg orikaeFlg = OrikaeFlg.NULL;
    
    /**
     * タイマ管理ID(タスクＩＤ)です。
     */
    private TaskId taskId = TaskId.NULL;

    /**
     * 対応基本IDです。
     */
    private TaiouId taiouId = TaiouId.NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComAlarmTimerManageEisBO() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 接続パス情報を指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     */
    public SComAlarmTimerManageEisBO(IConnectionPathInfo pathInfo) {
        super(pathInfo);
        setEisMessageId(MESSAGE_ID);
    }

    /**
     * <p>[概 要] アラーム設定IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return アラーム設定ID
     */
    public AlmsId getAlmsId() {
        return almsId;
    }

    /**
     * <p>[概 要] アラーム設定IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAlmsId アラーム設定ID
     */
    public void setAlmsId(AlmsId newAlmsId) {
        almsId = newAlmsId;
    }

    /**
     * <p>[概 要] 通知時間を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 通知時間
     */
    public TuchiMtm getTuchiMtm() {
        return tuchiMtm;
    }

    /**
     * <p>[概 要] 通知時間を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiMtm 通知時間
     */
    public void setTuchiMtm(TuchiMtm newTuchiMtm) {
        tuchiMtm = newTuchiMtm;
    }

    /**
     * <p>[概 要] タイマ管理ID(タスクＩＤ)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return タイマ管理ID(タスクＩＤ)
     */
    public TaskId getTaskId() {
        return taskId;
    }

    /**
     * <p>[概 要] タイマ管理ID(タスクＩＤ)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaskId タイマ管理ID(タスクＩＤ)
     */
    public void setTaskId(TaskId newTaskId) {
        taskId = newTaskId;
    }

    /**
     * <p>[概 要] 対応基本IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return taiouId 対応基本ID
     */
    public TaiouId getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(TaiouId newTaiouId) {
        taiouId = newTaiouId;
    }

    /**
     * <p>[概 要] 通知間隔を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return tuchiIntval 通知間隔
     */
    public TuchiIntval getTuchiIntval() {
        return tuchiIntval;
    }

    /**
     * <p>[概 要] 通知間隔を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTuchiIntval 通知間隔
     */
    public void setTuchiIntval(TuchiIntval newTuchiIntval) {
        tuchiIntval = newTuchiIntval;
    }

    /**
     * <p>[概 要] 繰り返し有効フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return tuchiIntval 繰り返し有効フラグ
     */
    public OrikaeFlg getOrikaeFlg() {
        return orikaeFlg;
    }

    /**
     * <p>[概 要] 繰り返し有効フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOrikaeFlg 繰り返し有効フラグ
     */
    public void setOrikaeFlg(OrikaeFlg newOrikaeFlg) {
        orikaeFlg = newOrikaeFlg;
    }


    /**
     * <p>[概 要] このクラスのインスタンスを生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pathInfo 接続パス情報
     * @return このクラスのインスタンス
     */
    protected AbstractEisMessage newInstance(IConnectionPathInfo pathInfo) {
        return new SComAlarmTimerManageEisBO(pathInfo);
    }

    /**
     * <p>[概 要] この電文オブジェクトのフォーマット情報を生成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return この電文オブジェクトのフォーマット情報
     */
    protected IEisMessageItem[] getFormat() {

        return new IEisMessageItem[] {commonHeader, almsId, tuchiMtm, tuchiIntval, orikaeFlg, taskId, taiouId};

    }

    /**
     * <p>[概 要] フォーマット情報に従って生成された電文項目オブジェクトの参照を
     *            更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param items 新しく生成された電文項目オブジェクトの配列
     */
    protected void updateItemReferences(IEisMessageItem[] items) {

        commonHeader = (NodeCommonHeader) items[0];
        almsId = (AlmsId) items[1];
        tuchiMtm = (TuchiMtm) items[2];
        tuchiIntval = (TuchiIntval) items[3];
        orikaeFlg = (OrikaeFlg) items[4];
        taskId = (TaskId) items[5];
        taiouId = (TaiouId) items[6];

    }
    
    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", almsId = ");
        sb.append(almsId);
        sb.append(", tuchiMtm = ");
        sb.append(tuchiMtm);
        sb.append(", tuchiIntval = ");
        sb.append(tuchiIntval);
        sb.append(", taskId = ");
        sb.append(taskId);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", orikaeFlg = ");
        sb.append(orikaeFlg);
        return sb.toString();

    }
    
    /**
     * <p>[概 要] 継承された抽象メソッドを実装します。</p>
     * <p>[詳 細] ポーティングにより追加した抽象メソッドであり、
     *            このメソッドを使用している箇所はありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/5/12 III-V1-4 追加</p>
     * @param paramMessageFormatInfo 未使用
     */
    public void setMessageFormatInfo(MessageFormatInfo paramMessageFormatInfo) {
        // 抽象メソッドを実装するのみとし、
        // メソッド内への処理の実装はしない。
    }

}

/*
 * $Log: SComAlarmTimerManageEisBO.java,v $
 * Revision 1.2  2017/05/17 04:16:19  h-koike
 * コーディング完了
 *
 */
