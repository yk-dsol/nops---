package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.comalarmanalyze;

import java.sql.SQLException;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MoktkiKbnCdConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.ComAlarmNoticeBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.ComAlarmNoticeGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] エンジン運転・故障共有警報処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class EngOpeTrblComAlarmBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngOpeTrblComAlarmBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "エンジン運転・故障共有警報処理";

    /**
     * 機能ＩＤです。
     */
    private static final String FUNCTION_ID = "A1009";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(EngOpeTrblComAlarmBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EngOpeTrblComAlarmBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {


        if (MHH.isDebug()) {
            MHH.debug("エンジン運転・故障共有警報処理を開始します。");
        }

        // 警報情報を取得する
        AbstractEditAlarmInfoGroup group = (AbstractEditAlarmInfoGroup) context
                        .get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);

        // 共有警報通知電文を取得する
        ComAlarmNoticeBO comAlarmNoticeBO =
            (ComAlarmNoticeBO) context.get(MonitoringMsgKeyConstants.COM_ALARM_NOTICE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("取得した警報情報：" + group);
        }

        try {
            //コネクション取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // エンジン運転・故障警報の共有判定
            ComJudgeBO paramBo = new ComJudgeBO();
            paramBo.setBillOyaId(group.getAlarmInfoGroup().getBillId().getValue());
            paramBo.setMoktkiKbn(MoktkiKbnCdConstants.ENGINE);
            ComJudgeDAO dao = new ComJudgeDAO(null);
            Iterator comJudgeIt = dao.select(conn, paramBo).iterator();

            // 共有判定フラグ
            boolean comJudgeFlg = false;

            if (comJudgeIt.hasNext()) {

                if (MHH.isDebug()) {
                    MHH.debug("【共有あり】");
                }

                // 該当データが存在した場合は共有有りと判断
                comJudgeFlg = true;
            }

            // 編集用警報情報の編集
            if (comJudgeFlg) {
                // 共有フラグに共有あり"1"をセット
                group.setKyoyuFlg(KyoyuFlgConstants.EXIST);
            } else {
                // 共有フラグに共有なし"0"をセット
                group.setKyoyuFlg(KyoyuFlgConstants.NONE);
            }

            // 判定後発生・復旧フラグが「発生」の場合
            if (group.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {

                if (MHH.isDebug()) {
                    MHH.debug("【発生】");
                }

                // 共有ビルがある場合は、共有ビルの数分処理を繰り返す
                while (comJudgeIt.hasNext()) {

                    // 共有判定を取得
                    ComJudgeBO row = (ComJudgeBO) comJudgeIt.next();

                    // 共有警報登録
                    comAlarmEntry(conn, group, row);

                    // 共有警報通知情報の編集
                    comAlarmNoticeBoEdit(group, comAlarmNoticeBO, row);

                }
            }

            // 判定後発生・復旧フラグが「復旧」の場合
            if (group.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {

                if (MHH.isDebug()) {
                    MHH.debug("【復旧】");
                }

                // 共有ビルがある場合
                if (comJudgeFlg) {

                    // 共有警報の削除
                    comAlarmDelete(conn, group);

                    // 共有ビルがある場合は、共有ビルの数分処理を繰り返す
                    while (comJudgeIt.hasNext()) {

                        // 共有判定を取得
                        ComJudgeBO row = (ComJudgeBO) comJudgeIt.next();
                        // 共有警報通知情報の編集
                        comAlarmNoticeBoEdit(group, comAlarmNoticeBO, row);
                    }
                }
            }


            if (MHH.isDebug()) {
                MHH.debug("エンジン運転・故障共有警報処理を終了します。");
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 共有警報の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param group 警報情報
     * @param row 停電警報共有判定
     * @throws SQLException データベースアクセスに失敗した場合
     */
    private void comAlarmEntry(DBConnection conn, AbstractEditAlarmInfoGroup group,
                               ComJudgeBO row) throws SQLException {

        // 共有警報の登録
        ComAlarmEntryBO paramBo = new ComAlarmEntryBO();
        ComAlarmEntryDAO dao = new ComAlarmEntryDAO(null);

        //警報ＩＤ
        paramBo.setKeihoId(group.getKeihoId());
        //ビルＩＤ
        paramBo.setBillId(row.getBillKoId());  //子ビルと判定されたビルID
        //監視装置ＩＤ
        paramBo.setSotiId(group.getAlarmInfoGroup().getSotiId().getValue());
        //警報種別ＣＤ
        paramBo.setKeihousbtCd(group.getAlarmInfoGroup().getKeihouSbtCd().getValue());
        //地気端子種別ＣＤ
        paramBo.setTikitansisbtCd(group.getAlarmInfoGroup().getTikitansiSbtCd().getValue());
        //停電マスクフラグ
        paramBo.setTidenmskFlg(group.getAlarmInfoGroup().getTidenMskFlg().getValue());
        //警報マスクフラグ
        paramBo.setKeihoMskFlg(group.getAlarmInfoGroup().getKeihoMskFlg().getValue());
        //警報識別CD
        paramBo.setKeihoSibtCd(group.getAlarmInfoGroup().getKeihoSibtCd().getValue());
        //警報識別詳細CD
        paramBo.setKeihoSistCd(group.getAlarmInfoGroup().getKeihoSistCd().getValue());
        //レコード更新者
        paramBo.setRecUpdateId(FUNCTION_ID);
        dao.insert(conn, paramBo);
    }


    /**
     * <p>[概 要] 共有警報の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param group 警報情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void comAlarmDelete(DBConnection conn, AbstractEditAlarmInfoGroup group)
                    throws SQLException {

        // 共有警報の削除
        ComAlarmDeleteBO paramBo = new ComAlarmDeleteBO();
        ComAlarmDeleteDAO dao = new ComAlarmDeleteDAO(null);

        paramBo.setKeihoId(group.getHAKeihoId()); //警報ID

        dao.delete(conn, paramBo);

    }

    /**
     * <p>[概 要] 共有警報通知電文を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 受信した警報情報
     * @param bo 共有警報通知電文
     * @param row 子ビル情報
     */
    private void comAlarmNoticeBoEdit(AbstractEditAlarmInfoGroup group,
                                        ComAlarmNoticeBO bo,
                                        ComJudgeBO row) {

        // 共有警報通知情報の編集
        ComAlarmNoticeGroup comGroup = new ComAlarmNoticeGroup();
        //ブロック支店ＣＤ
        comGroup.setSitenCd(row.getSitenKoCd());
        //県域支店ＣＤ
        comGroup.setEigyoCd(row.getEigyoKoCd());
        //サービスセンタＣＤ
        comGroup.setScCd(row.getScKoCd());
        //ビルＩＤ
        comGroup.setBillId(row.getBillKoId());
        //発生警報ＩＤ
        if (group.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
            //判定後発生・復旧フラグ = 発生の場合は、警報ＩＤをセット
            comGroup.setGenId(group.getKeihoId());
        } else if (group.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            //判定後発生・復旧フラグ = 復旧の場合は、発生中警報ＩＤをセット
            comGroup.setGenId(group.getHAKeihoId());
        }
        //発生・復旧フラグに判定後発生・復旧フラグをセット
        comGroup.setHeHuFlg(group.getHanteiHeHuFlg());
        //監視装置ＩＤ
        comGroup.setSotiId(group.getAlarmInfoGroup().getSotiId().getValue());
        //監視設備資産管理会社ＣＤに資産管理会社ＣＤ（装置）をセット
        comGroup.setSSisnkaiCd(group.getAlarmInfoGroup().getSisnkaiSoCd().getValue());
        //警報種別ＣＤ
        comGroup.setKeihousbtCd(group.getAlarmInfoGroup().getKeihouSbtCd().getValue());
        //地気端子種別ＣＤ
        comGroup.setTikitansisbtCd(group.getAlarmInfoGroup().getTikitansiSbtCd().getValue());
        //Ｍ計・簡易ＲＥ種別フラグ
        comGroup.setMbFlg(group.getAlarmInfoGroup().getMbFlg().getValue());
        //停電マスクフラグ
        comGroup.setTidenmskFlg(group.getAlarmInfoGroup().getTidenMskFlg().getValue());
        //警報マスクフラグ
        comGroup.setKeihoMskFlg(group.getAlarmInfoGroup().getKeihoMskFlg().getValue());
        //警報識別ＣＤ
        comGroup.setKeihoSibtCd(group.getAlarmInfoGroup().getKeihoSibtCd().getValue());
        //警報識別詳細ＣＤ
        comGroup.setKeihoSistCd(group.getAlarmInfoGroup().getKeihoSistCd().getValue());

        bo.getComAlarmNoticeList().add(comGroup);

    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: EngOpeTrblComAlarmBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
