package jp.co.ntt_f.ops.client.support.support.supportbasic.common;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.support.common.SComAllAreaEventThread;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SupportOpcChangeBO;
import jp.co.ntt_f.ops.message.cs.support.common.SupportOpcChangeListBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] OPC表示区分変更ユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/24 内海 淳 初版
 */
public abstract class SupportOpcChangeUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportOpcChangeUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * メッセージIDです。
     */
    public static final String MESSAGE_ID = "BF0450";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportOpcChangeUtil.class);

    /**
     * 東接続OPC区分
     */
    private static final int EAST_OPC = 1;

    /**
     * 西接続OPC区分
     */
    private static final int WEST_OPC = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private SupportOpcChangeUtil() {
    }

    /**
     * <p>[概 要] OPC表示区分変更を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo OPC表示区分変更情報
     * @param parentFrame 親画面の骨格実装
     */
    public static void changeTaiouOpc(SupportOpcChangeBO bo, AbstractFrame parentFrame) {
        List lstInfo = new ArrayList();
        lstInfo.add(bo);
        changeTaiouOpc(lstInfo, parentFrame);
    }

    /**
     * <p>[概 要] OPC表示区分変更を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param lstInfo OPC表示区分変更情報リスト
     * @param parentFrame 親画面の骨格実装
     */
    public static void changeTaiouOpc(List lstInfo, AbstractFrame parentFrame) {
        SupportOpcChangeListBO bo = new SupportOpcChangeListBO();
        SupportOpcChangeBO boWork = null;
        // ユーザIDの設定を行う
        for (int i = 0; i < lstInfo.size(); i++) {
            if (!(lstInfo.get(i) instanceof SupportOpcChangeBO)) {
                continue;
            }
            boWork = (SupportOpcChangeBO)lstInfo.get(i);
            lstInfo.set(i, boWork);
        }
        bo.setSupportOpcChangeList(lstInfo);
        changeTaiouOpc(bo, parentFrame);
    }

    /**
     * <p>[概 要] OPC表示区分変更を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo OPC表示区分変更情報
     * @param parentFrame 親画面の骨格実装
     */
    private static void changeTaiouOpc(SupportOpcChangeListBO bo, AbstractFrame parentFrame) {

        // メッセージID設定
        bo.setMessageId(MESSAGE_ID);
        List lstSupportOpcChangeList = bo.getSupportOpcChangeList();

        if (MHH.isDebug()) {
            MHH.debug("■■■OPC表示区分変更ユーティリティ Start");
        }

        // パラメータチェック
        if (!checkParam(lstSupportOpcChangeList)) {
            if (MHH.isDebug()) {
                MHH.debug("□□□パラメータ異常");
            }
            return;
        }

        // 東西振り分け処理
        List lstEastSupportData = new ArrayList();
        List lstWestSupportData = new ArrayList();
        SupportOpcChangeBO workBo = null;
        for (int i = 0; i < lstSupportOpcChangeList.size(); i++) {
            workBo = (SupportOpcChangeBO)lstSupportOpcChangeList.get(i);
            if (workBo.getTaiouOpcSbtCd() == EAST_OPC) {
                lstEastSupportData.add(workBo);
            } else if (workBo.getTaiouOpcSbtCd() == WEST_OPC) {
                lstWestSupportData.add(workBo);
            }
        }

        if (lstEastSupportData.size() == 0
                && lstWestSupportData.size() == 0) {
            if (MHH.isDebug()) {
                MHH.debug("□□□対象無し");
            }
            return;
        }

        SupportOpcChangeListBO[] reqBo = null;
        if (lstEastSupportData.size() > 0
                && lstWestSupportData.size() > 0) {
            // 全国処理
            if (MHH.isDebug()) {
                MHH.debug("■■■片側処理(全国)");
            }
            reqBo = new SupportOpcChangeListBO[2];
            reqBo[0] = new SupportOpcChangeListBO(bo);
            reqBo[1] = new SupportOpcChangeListBO(bo);
            reqBo[0].setTaiouOpcSbtCd(EAST_OPC);
            reqBo[1].setTaiouOpcSbtCd(WEST_OPC);
            reqBo[0].setSupportOpcChangeList(lstEastSupportData);
            reqBo[1].setSupportOpcChangeList(lstWestSupportData);
            reqBo[0].setOpcSbtCd(EAST_OPC);
            reqBo[1].setOpcSbtCd(WEST_OPC);
        } else if (lstEastSupportData.size() > 0) {
            // 片側処理(東)
            if (MHH.isDebug()) {
                MHH.debug("■■■片側処理(東)");
            }
            reqBo = new SupportOpcChangeListBO[1];
            reqBo[0] = new SupportOpcChangeListBO(bo);
            reqBo[0].setTaiouOpcSbtCd(EAST_OPC);
            reqBo[0].setSupportOpcChangeList(lstEastSupportData);
            reqBo[0].setOpcSbtCd(EAST_OPC);
        } else if (lstWestSupportData.size() > 0) {
            // 片側処理(西)
            if (MHH.isDebug()) {
                MHH.debug("■■■片側処理(西)");
            }
            reqBo = new SupportOpcChangeListBO[1];
            reqBo[0] = new SupportOpcChangeListBO(bo);
            reqBo[0].setTaiouOpcSbtCd(WEST_OPC);
            reqBo[0].setSupportOpcChangeList(lstWestSupportData);
            reqBo[0].setOpcSbtCd(WEST_OPC);
        }

        // サーバ側処理を非同期で行うスレッドを生成します。
        SComAllAreaEventThread thrd = new SComAllAreaEventThread(parentFrame, reqBo);
        thrd.start();

        if (MHH.isDebug()) {
            MHH.debug("■■■OPC表示区分変更ユーティリティ End");
        }
    }

    /**
     * <p>[概 要] OPC表示区分変更情報リストのパラメータのチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return パラメータチェック結果 true:OK false:NG
     * @param lstWork OPC表示区分変更情報リスト
     */
    private static boolean checkParam(List lstWork) {
        SupportOpcChangeBO workBo = null;
        if (lstWork == null
                || lstWork.size() == 0) {
            if (MHH.isDebug()) {
                MHH.debug("□□□supportOpcChangeList == null");
            }
            return false;
        }
        for (int i = 0; i < lstWork.size(); i++) {
            if (!(lstWork.get(i) instanceof SupportOpcChangeBO)) {
                if (MHH.isDebug()) {
                    MHH.debug("□□□bo != SupportOpcChangeBO");
                }
                return false;
            }
            workBo = (SupportOpcChangeBO)lstWork.get(i);
            if (workBo.getTaiouId() == NullValueConstants.LONG_NULL) {
                if (MHH.isDebug()) {
                    MHH.debug("□□□taiouId == null");
                }
                return false;
            }
        }
        return true;
    }
}

/*
 * $Log: SupportOpcChangeUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
